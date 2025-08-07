package Exile.service.module;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ModuleManager {

    private static final List<Module> modules = new CopyOnWriteArrayList<Module>();

    public ModuleManager() {
        addModules();
    }

    public void addModules() {

    }

    public List<Module> getModules() {
        return modules;
    }



}
