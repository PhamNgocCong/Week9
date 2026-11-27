import java.util.ArrayList;
import java.util.List;

interface FileSystemItem{
    void print(String indent);
}

class FileItem implements FileSystemItem{
    private String name;
    private int size;

    public FileItem(String name,int size){
        this.name=name;
        this.size=size;
    }
    @Override
    public void print(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + "KB)");
    }
}

class Shortcut implements FileSystemItem{
    private String name;
    private FileSystemItem target;
    private String targetPath;

    public Shortcut(String name, FileSystemItem target, String targetPath){
        this.name=name;
        this.target=target;
        this.targetPath=targetPath;
    }
    @Override
    public void print(String indent){
        System.out.println(indent+"Shortcut: "+ name + " -> "+ targetPath);
    }
}
class Folder implements FileSystemItem {
    private String name;
    private List<FileSystemItem> items=new ArrayList<>();

    public Folder(String name){
        this.name=name;
    }
    public void add(FileSystemItem item) {
        items.add(item);
    }

    @Override
    public void print(String indent){
        System.out.println(indent+"Folder: "+name);
        for (FileSystemItem item:items){
            item.print(indent + " ");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("docs");

        FileItem aTxt = new FileItem("a.txt", 12);
        FileItem bTxt = new FileItem("b.txt", 8);
        Shortcut aShortcut = new Shortcut("a-shortcut", aTxt, "/root/docs/a.txt");
        FileItem readmeMd = new FileItem("readme.md", 4);

        docs.add(aTxt);
        docs.add(bTxt);
        docs.add(aShortcut);

        root.add(docs);
        root.add(readmeMd);

        root.print("");
    }
}
