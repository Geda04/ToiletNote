package files;

import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.File;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

import utils.Updater;

import static panels.suportcomp.SupportMethod.getChoseong;

import toilet.Toilet;
import toilet.ToiletGroup;

public class FileManager {
    public static JFileChooser fileChooser = new JFileChooser();
    public static FileNameExtensionFilter filter = new FileNameExtensionFilter("Serialized Data", "ser");
    public static void saveData(AppData data) {
        File file = new File("Java/lecture/src/data/data.ser");
        file.getParentFile().mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static AppData loadData() {
        File file = new File("Java/lecture/src/data/data.ser");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (AppData) ois.readObject();
        } catch (Exception e) {
            return new AppData();
        }
    }
    public static void doShareData(List<Integer> ids, List<String> names) {
        fileChooser.setFileFilter(filter);
        int result = fileChooser.showSaveDialog(null);
        if (result == JFileChooser.CANCEL_OPTION || result == JFileChooser.ERROR_OPTION) {
             return;
        }
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            if (!selectedFile.getName().endsWith(".ser")) {
                selectedFile = new File(selectedFile.getAbsolutePath() + ".ser");
            }
            selectedFile.getParentFile().mkdirs();
            AppData shareData = new AppData();
            for (int id : ids) {
                shareData.pushToilet(AppData.getInstance().getToilet(id));
            }
            for (String name : names) {
                shareData.pushGroup(AppData.getInstance().getGroup(name));
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(selectedFile))) {
                oos.writeObject(shareData);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public static void getShareData() {
        fileChooser.setFileFilter(filter);
        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.CANCEL_OPTION || result == JFileChooser.ERROR_OPTION) {
            return;
        }
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            AppData sharedData = new AppData();
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(selectedFile))) {
                sharedData = (AppData) ois.readObject();
            } catch (Exception e) {
                return;
            }
            for (ToiletGroup group : sharedData.getGroups()) {
                ToiletGroup newGroup;
                if (AppData.getInstance().GroupExists(group.getGroupName())) {
                    newGroup = new ToiletGroup(group.getGroupName() + " shared");
                } else {
                    newGroup = new ToiletGroup(group.getGroupName());
                }
                for (int id : group.getToiletIds()) {
                    Toilet sharedToilet = sharedData.getToilet(id);
                    Toilet newToilet = new Toilet();
                    if (AppData.getInstance().ToiletExists(sharedToilet.getName())) {
                        newToilet.setName(sharedToilet.getName() + " shared");
                    } else {
                        newToilet.setName(sharedToilet.getName());
                    }
                    newToilet.setChoseong(getChoseong(newToilet.getName()));
                    newToilet.setLocation(sharedToilet.getLocation());
                    newToilet.setNotes(sharedToilet.getNotes());
                    newToilet.setTimeSlots(sharedToilet.getTimeSlots());
                    AppData.getInstance().pushToilet(newToilet);
                    newGroup.push(newToilet.getId());
                    sharedData.popToilet(id);
                }
                AppData.getInstance().pushGroup(newGroup);
            }
            for (Toilet toilet : sharedData.getToilets()) {
                Toilet newToilet = new Toilet();
                if (AppData.getInstance().ToiletExists(toilet.getName())) {
                    newToilet.setName(toilet.getName() + " shared");
                } else {
                    newToilet.setName(toilet.getName());
                }
                newToilet.setChoseong(toilet.getChoseong());
                newToilet.setLocation(toilet.getLocation());
                newToilet.setNotes(toilet.getNotes());
                newToilet.setTimeSlots(toilet.getTimeSlots());
                AppData.getInstance().pushToilet(newToilet);
            }
            Updater.update();
        }
    }
}
