/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package music;

/**
 *
 * @author sharma_au
 */
public class Music {
    public static void tune(Instrument i) {
      i.play(Note.MIDDLE_C);
      i.play(Note.C_SHARP);
        // ...
		//play note MIDDLE_C
		//play note C_SHARP
    }
    public static void main(String[] args){
      Guitar guitar = new Guitar();
      Flute flute = new Flute();

      tune(guitar);
      tune(flute);
		//create objects of Flute and Guitar
		//call tune method
    
        System.out.println("End of program.");
  }
}
