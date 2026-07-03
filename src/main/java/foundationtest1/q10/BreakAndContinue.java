void main() {
    int[] nombres = {45, 25, 36, 12, 78, 90, 23, 56};

    int[][] table = {
            {1, 2, 3},
            {78, 5, 7},
            {7, 8, 78}
    };

    var searchFor = 78;

    // Break sans étiquette

    for (var i = 0; i < nombres.length; i++) {
        if (nombres[i] == searchFor) {
            IO.println("Found " + searchFor + " at index " + i);
            break; // quitte la boucle for
        }
    }

    // Break avec étiquette

    outerloop:
    for (var i = 0; i < table.length; i++) {
        innerloop:
        for (var j = 0; j < table[i].length; j++) {
            if (table[i][j] == searchFor) {
                IO.println("Found " + searchFor + " at index " + j + "," + i);
                break outerloop; // quitte la boucle for externe
            }
        }
    }

    // Continue sans étiquette

    var message = "La navette roule en direction de Saint-Nazaire.";
    var nCount = 0;

    for (var i = 0; i < message.length(); i++) {
        if (message.charAt(i) != 'n')
            continue; // passe à l'itération suivante si le caractère n'est pas 'n'
        nCount++;
    }

    IO.print("Il y a " + nCount + " n dans le message : " + message);

    // Continue avec étiquette

    var subString = "roule";
    var resultat = "Je n'ai pas trouvé le mot : " + subString;

    loop:
    for (var i = 0; i < (message.length() - subString.length()); i++) {
        var subStringLength = subString.length();
        var subStringIndex = 0;
        var messageIndex = i;
        while (subStringLength-- > 0) {
            if (message.charAt(messageIndex++) != subString.charAt(subStringIndex++))
                // Si les 2 caractères ne correspondent pas,
                // on passe au caractère suivant dans le message.
                continue loop;
        }
        // Tous les caractères on été trouvé.
        resultat = subString + " est trouvé dans : " + message;
        break; // on arrête de chercher.
    }
    IO.println("\r\n" + resultat);
}