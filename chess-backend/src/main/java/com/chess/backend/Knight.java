package com.chess.backend;

import javax.swing.*;
import java.util.ArrayList;


public class Knight extends Piece{

    private ImageIcon icon;


    public Knight(COLOUR colour, Coordinate OGcoord) {
        super(ID.KNIGHT, colour, OGcoord);
        if (getColour() == COLOUR.B)
            icon = new ImageIcon(getClass().getResource("/BKnight.png"));
        else if (getColour() == COLOUR.W)
            icon = new ImageIcon(getClass().getResource("/WKnight.png"));
    }

    public Knight(Knight original) {
        super(original);
        this.icon = original.icon;
    }


    @Override
    public Knight makeCopy() {
        return new Knight(this);
    }


    @Override
    public ArrayList<Coordinate> getRawMoves(Pieces pieces) {
        ArrayList<Coordinate> front = Move.frontKnight(pieces,this);
        ArrayList<Coordinate> right = Move.backKnight(pieces,this);
        ArrayList<Coordinate> back = Move.rightKnight(pieces,this);
        ArrayList<Coordinate> left = Move.leftKnight(pieces,this);

        front.addAll(right);
        back.addAll(left);
        front.addAll(back);

        return front;
    }

    @Override
    public ImageIcon getImageIcon() {
        return icon;
    }

}
