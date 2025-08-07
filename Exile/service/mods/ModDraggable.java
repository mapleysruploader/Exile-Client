package Exile.service.mods;

import Exile.layout.gui.hud.IRenderer;
import Exile.layout.gui.hud.ScreenPosition;
import Exile.util.Configuration.FileManager;

import java.io.File;

public abstract class ModDraggable extends Mod implements IRenderer {

    protected ScreenPosition pos;

    public ModDraggable() {
        pos = loadPositionFromFile();
    }


    public final int getLineOffset(ScreenPosition pos, int lineNum) {
        return pos.getAbsoluteY() + getLineOffset(lineNum);
    }

    private File getFolder() {
        File folder = new File(FileManager.getModsDir(), this.getClass().getSimpleName());
        folder.mkdirs();
        return folder;
    }
    @Override
    public ScreenPosition load() {
        return pos;
    }
    private ScreenPosition loadPositionFromFile() {
        ScreenPosition loaded = FileManager.readFromJson(new File(getFolder(), "pos.json"), ScreenPosition.class);

        if(loaded == null) {
            loaded = ScreenPosition.fromRelativePosition(0.5, 0.5);
            this.pos = loaded;
            savePositionToFile();
        }
        return loaded;
    }

    @Override
    public void save(ScreenPosition pos) {
        this.pos = pos;
        savePositionToFile();
    }

    private void savePositionToFile() {
        FileManager.writeJsonToFile(new File(getFolder(), "pos.json"), pos);
    }

    private int getLineOffset(int lineNum) {
        return (font.FONT_HEIGHT + 3) * lineNum;
    }

}
