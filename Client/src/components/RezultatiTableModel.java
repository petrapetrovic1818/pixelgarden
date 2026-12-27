/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package components;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author PC
 */
public class RezultatiTableModel extends AbstractTableModel {

    private List<String> rezultati;
    private String[] columnNames = {"Prethodni rezultati"};
    private Class[] columnClasses = {String.class};

    public RezultatiTableModel(List<String> rezultati) {
        this.rezultati = rezultati;
    }
    
    
    
    @Override
    public int getRowCount() {
        return rezultati.size() - 1;
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return rezultati.get(rowIndex);
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnClasses[columnIndex];
    }
    
    
    
}
