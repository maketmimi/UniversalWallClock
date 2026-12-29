package GUI;

import GUI.helpers.GridBagConstraintsBuilder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;

public class SelectTimeZoneDialog extends JDialog {

    public static ZoneId[] getZoneIDFromUser(JFrame parent){

        SelectTimeZoneDialog selectTimeZoneDialog = new SelectTimeZoneDialog(parent);
        
        selectTimeZoneDialog.setVisible(true);
        
        return selectTimeZoneDialog._selectedZoneID;
    }
    
    private void initialize_buttonsPanel(){
        
        Font buttonsFont = new Font("Comic Sans MS", Font.BOLD, 20);
        
        // _buttonsPanel
        _buttonsPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        
        // _cancelButton
        _cancelButton.setFont(buttonsFont);
        _cancelButton.setPreferredSize(new Dimension(100, 30));
        _cancelButton.addActionListener(this::cancelButtonClicked);
        _buttonsPanel.add(_cancelButton);

        // _okButton
        _okButton.setEnabled(false);
        _okButton.setFont(buttonsFont);
        _okButton.setPreferredSize(new Dimension(100, 30));
        this.getRootPane().setDefaultButton(_okButton);
        _okButton.addActionListener(this::okButtonClicked);
        _buttonsPanel.add(_okButton);
                
    }
    
    private void initialize_jLTimeZones(){
        
        String[] allAvalibleZoneIDs = ZoneId.getAvailableZoneIds().toArray(new String[0]);

        Arrays.sort(allAvalibleZoneIDs);
        
        _jLTimeZones = new JList<>(allAvalibleZoneIDs);
        
        _jLTimeZones.addListSelectionListener(this::selectionChanged);
        _jLTimeZones.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        _jLTimeZones.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        
    }
    
    private void initializeComponents(){
        
        // this dialog 
        this.setTitle("Univirsal Clock - Select Time Zone");
        this.setMinimumSize(new Dimension(500, 500));
        this.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        this.setLayout(new GridBagLayout());
        this.setLocationRelativeTo(getOwner());

        // _dialogTitle
        _dialogTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        _dialogTitle.setForeground(Color.BLACK);
        this.add(_dialogTitle, GridBagConstraintsBuilder.CreateConstraint(0, 0, new Insets(5, 5, 5, 5)));
     
        // _jLTimeZones
        initialize_jLTimeZones();
        
        // _jScrlTimeZones
        _jScrlTimeZones.setViewportView(_jLTimeZones);
        this.add(_jScrlTimeZones, GridBagConstraintsBuilder.CreateConstraint(0, 1, 1.0, 1.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 10, 10, 10)));
        
        // _buttonsPanel
        initialize_buttonsPanel();
        this.add(_buttonsPanel, GridBagConstraintsBuilder.CreateConstraint(0, 2, 1.0, 0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(10, 10, 10, 0)));
    }
    
    private SelectTimeZoneDialog(JFrame parent) {

        super(parent, true);
        
        initializeComponents();
        
    }

    private ZoneId[] getZoneIDsFromStrings(List<String> zoneIDStrings){
        
        ZoneId[] zoneIds = new ZoneId[zoneIDStrings.size()];
        
        for (int i = 0; i < zoneIDStrings.size(); i++)
        {
            zoneIds[i] = ZoneId.of(zoneIDStrings.get(i));
        }
        
        return zoneIds;
    }
    
    private void okButtonClicked(ActionEvent e){
        
        if (_jLTimeZones.getSelectedIndex() == -1) return;
        
        _selectedZoneID = getZoneIDsFromStrings(_jLTimeZones.getSelectedValuesList());
        this.dispose();
    }
    
    private void cancelButtonClicked(ActionEvent e){
        
        _selectedZoneID = null;
        this.dispose();
        
    }

    private void selectionChanged(ListSelectionEvent e){
        
        _okButton.setEnabled(_jLTimeZones.getSelectedIndex() != -1);
        
    }
    
    // fields
    
    private final JLabel _dialogTitle = new JLabel("Select Time Zone", JLabel.CENTER);
    private final JButton _okButton = new JButton("OK");
    private final JButton _cancelButton = new JButton("Cancel");
    private final JPanel _buttonsPanel = new JPanel();
    private JList<String> _jLTimeZones;
    private final JScrollPane _jScrlTimeZones = new JScrollPane();
 
    // null if the read operation was cancled
    private ZoneId[] _selectedZoneID = null;
    
}
