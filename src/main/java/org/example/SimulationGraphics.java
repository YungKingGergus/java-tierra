package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class SimulationGraphics extends JFrame {
    private static int CELL_THICKNESS = 1;
    private static int BUFFER_THICKNESS = 0;
    private int width;
    private int height;
    private BufferedImage screenBuffer;

    public SimulationGraphics(int width, int height) {
        this.width = width;
        this.height = height;
        screenBuffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        setVisible(true);
        setSize(width, height);
        setLocation(0,0);
    }

    public void paint(Graphics g) {
        g.drawImage(screenBuffer, 0, 0, null);
    }

    public void timeStep(CellManager cellManager, MemoryManager memoryManager) {
        /*for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                screenBuffer.setRGB(x, y, packRgb(0, 0, 0));
            }
        }*/
        screenBuffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (Cell cell : cellManager.getCellList()) {
            for (int i = cell.getLowAllocatedMotherMemoryAddressInclusive(); i < cell.getHighAllocatedMotherMemoryAddressExclusive(); i++) {
                int x = i / height;
                int y = i % height;
                GenomeOccurrenceValue genomeOccurrenceValue = cellManager.getValueFromGenomeOccurrenceMap(cell, memoryManager);
                if (genomeOccurrenceValue == null) {
                    continue;
                }
                int rgb = packRgb(genomeOccurrenceValue.getR(), genomeOccurrenceValue.getG(), genomeOccurrenceValue.getB());
                for (int aux = 0; aux < CELL_THICKNESS; aux++) {
                    screenBuffer.setRGB(x + aux, y, rgb);
                }
                if (i == cell.getHighAllocatedMotherMemoryAddressExclusive() - 1) {
                    rgb = packRgb(255, 255, 255);
                    for (int auxY = y; auxY < y + BUFFER_THICKNESS; auxY++) {
                        for (int auxX = 0; auxX < CELL_THICKNESS; auxX++) {
                            if (auxY >= height - 1) {
                                continue;
                            }
                            screenBuffer.setRGB(x + auxX, auxY, rgb);
                        }
                    }
                }
                //System.out.println(screenBuffer.getRGB(x,y));
            }
        }

        repaint();
    }

    private static int packRgb(int r, int g, int b) {
        return (0xFF << 24) | (r << 16) | (g << 8) | b; // Alpha forced to 255
    }
}

