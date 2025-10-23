package es.etg.rec.writers;

public abstract interface UniversalWriter{

    abstract void setTitle(String title);
    abstract void setContent(String content);
    abstract void setFinal(String finalPart);
    abstract void setFileFolder(String fileFolder);
    abstract boolean generateFile(String fileNoExtension);
}
