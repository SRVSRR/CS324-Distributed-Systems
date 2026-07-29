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
interface Instrument {
    void play(Note n);
}

// the only differnece would be the guitar and flute classes would implement the Instrument interface and override the play method to provide their own implementation for playing a note. Have the extends be exchanged with implements