package semester1.practice12;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Task14 {
    public static void run(){
        HashSet<MutableTag> mutableTag = new HashSet<>();
       MutableTag t = new MutableTag("java");

       mutableTag.add(t);
       /*
        System.out.println(mutableTag.contains(t));
        t.setLabel("kotlin");
        System.out.println(mutableTag.contains(t));
        System.out.println(mutableTag.remove(t));
        System.out.println(mutableTag);
        System.out.println(mutableTag.size());
        */
        //Правильний варіант
        mutableTag.remove(t);
        t.setLabel("kotlin");
        mutableTag.add(t);
        System.out.println(mutableTag.toString());
        System.out.println(mutableTag.contains(t));
        System.out.println(mutableTag.size());


    }
}
class  MutableTag{
    private String label;
    MutableTag(String label){this.label=label;}

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return " "+getLabel()+" ";
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(label);
    }

    @Override
    public boolean equals(Object obj) {
        if (this==obj) return true;
        if (obj==null||getClass()!=obj.getClass())return false;
        MutableTag tag = (MutableTag) obj;
        return Objects.equals(this.label, tag.label);
    }
    public void setLabel(String kotlin) {
        this.label = kotlin;
    }
}
