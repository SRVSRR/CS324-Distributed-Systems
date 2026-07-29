// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package music;

public class Guitar implements Instrument {
   @Override
    public void play(Note n) {
        System.out.println("Guitar is playing " + n);
    }
}
