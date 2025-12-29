package com.chess.gui;

import com.chess.backend.*;

public class Main {

    public static void main(String[] args) {
        Pieces pieces = new Pieces();
        pieces.setGUIGame(true);
        new GUIBoard(pieces);
    }
}

