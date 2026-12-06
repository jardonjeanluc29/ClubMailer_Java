package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;

import java.nio.charset.Charset;
import java.util.List;

public record ResultatLecture (
        List<Participant> listeParticipants,
        int lignesTotalesFichierBrut,
        Charset encodage,
        String delimiter

){
    // Constructeur Compact : Rend Immuable/Final car meme si la List ne vient pas d'un ToList() elle peut être modifiable.
    public ResultatLecture {
        listeParticipants = List.copyOf(listeParticipants);
    }
    // Version Canonique complête pour expliciter ce qu on fait au dessus (qui rend quoi qu'il arrive la List Immuable/Final) :
    /*
    public ResultatLecture(List<Participant> listeParticipants, int lignesTotalesFichierBrut) {
        this.listeParticipants = List.copyOf(listeParticipants);
        this.lignesTotalesFichierBrut = lignesTotalesFichierBrut;
    }
     */


}


