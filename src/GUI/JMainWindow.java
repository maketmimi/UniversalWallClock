package GUI;

import GUI.helpers.ComponentFactory;
import GUI.helpers.GUIResources;
import GUI.helpers.GridBagConstraintsBuilder;
import GUI.helpers.PopUpMenuAdapter;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.time.ZoneId;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import javax.swing.ToolTipManager;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

public class JMainWindow extends JFrame{

    private void initialize_clockPopUpMenu(){
        
        
        JMenuItem addClock = new JMenuItem("Add Clock", GUIResources.addMenuIcon);
        addClock.setFont(GUIResources.menuItmesFont);
        addClock.addActionListener(this::addClockMenuItemClicked);

        _removeClockMenuItem.setFont(GUIResources.menuItmesFont);
        _removeClockMenuItem.addActionListener(this::removeClockMenuItemClicked);
        
        // fullScreenToggle
        JCheckBoxMenuItem fullScreenToggle = new JCheckBoxMenuItem("Full Screen", GUIResources.fullScreenMenuIcon, false);
        fullScreenToggle.setFont(GUIResources.menuItmesFont);
        fullScreenToggle.setForeground(Color.BLACK);
        fullScreenToggle.addItemListener(this::fullScreenToggle_StateChanged);
        
        _clockPopUpMenu.add(addClock);
        _clockPopUpMenu.add(_removeClockMenuItem);
        _clockPopUpMenu.addSeparator();
        _clockPopUpMenu.add(fullScreenToggle);
        _clockPopUpMenu.addPopupMenuListener(new PopUpMenuAdapter() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {

                clockPopupMenuWillBecomeVisible(e);

            }
        });
    }
    
    private void initializeFooter(){
        
        Dimension logoDimensions = new Dimension(20, 20);
        
        JLabel jLblMalekALtamimiLogoDisplay = new JLabel();
        jLblMalekALtamimiLogoDisplay.setPreferredSize(logoDimensions);
        jLblMalekALtamimiLogoDisplay.setHorizontalAlignment(JLabel.CENTER);
        jLblMalekALtamimiLogoDisplay.setIcon(new ImageIcon(GUIResources.malekAltamimiLogo.getScaledInstance(logoDimensions.width, logoDimensions.height, Image.SCALE_SMOOTH)));
        jLblMalekALtamimiLogoDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLblMalekALtamimiLogoDisplay.setToolTipText("Click to visit Altamimi.ly");
        jLblMalekALtamimiLogoDisplay.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                malekAltamimiPorfolioLinkClicked(e);

            }

        });

        
        JLabel jLblMalekAltamimiPortfolioLink = ComponentFactory.CreateSimpleJLable("Altamimi.ly", Color.BLACK, JLabel.CENTER, new Font("Comic Sans MS", Font.BOLD, 15));
        jLblMalekAltamimiPortfolioLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLblMalekAltamimiPortfolioLink.setToolTipText("Click to visit Altamimi.ly");
        jLblMalekAltamimiPortfolioLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                malekAltamimiPorfolioLinkClicked(e);

            }
            
            @Override
            public void mouseExited(MouseEvent e) {

                malekAltamimiPorfolioLinkMouseExited(e);

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                
                malekAltamimiPorfolioLinkMouseEntered(e);
            
            }
            
        });
        
        _jPnlFooter.setLayout(new GridBagLayout());
        _jPnlFooter.setOpaque(false);
        _jPnlFooter.add(jLblMalekAltamimiPortfolioLink, GridBagConstraintsBuilder.CreateConstraint(0, 0, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 3, 3, 3)));
        _jPnlFooter.add(jLblMalekALtamimiLogoDisplay, GridBagConstraintsBuilder.CreateConstraint(1, 0, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 3, 3, 3)));
    }
    
    private void initializeComponents(){
        
        // this JFrame
        this.setTitle("Universal Clock");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setIconImage(GUIResources.appIocn);
        this.setMinimumSize(new Dimension(500, 500));
        this.setLayout(new GridBagLayout());
        this.setLocationRelativeTo(null);

        // _clocksPanel
        _clocksPanel.setLayout(new GridBagLayout());
        this.add(_clocksPanel, GridBagConstraintsBuilder.CreateConstraint(0, 0, 1.0, 1.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH));
        
        // _clockPopUpMenu
        initialize_clockPopUpMenu();
        _clocksPanel.setComponentPopupMenu(_clockPopUpMenu);
        
        // _jPnlFooter
        initializeFooter();
        this.add(_jPnlFooter, GridBagConstraintsBuilder.CreateConstraint(0, 1, 1.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(3, 10, 3, 10)));
    }
    
    public JMainWindow(){
        
        initializeComponents();
        
        addClock(ZoneId.systemDefault()); // adds a default local clock
    }
    
    private void addClockMenuItemClicked(ActionEvent e){
        
        addClocks(SelectTimeZoneDialog.getZoneIDFromUser(this));
        
    }
    
    private void addClocks(ZoneId[] zoneIDs){
        
        if (zoneIDs == null) return;
        
        for (var zoneID : zoneIDs)
            addClock(zoneID);

    }
    
    private void addClock(ZoneId timeZoneID){
        
        if (timeZoneID == null) return;
        
        ZonedClockPanel clockPanelToAdd = new ZonedClockPanel(timeZoneID);
        clockPanelToAdd.setComponentPopupMenu(_clockPopUpMenu);

        _zonedClocks.add(clockPanelToAdd);
        
        refereshClocksPanel();
    }

    private void refereshClocksPanel(){
        
        _clocksPanel.removeAll();
        
        final int numberOfColumns = (int) Math.ceil(Math.sqrt(_zonedClocks.size()));
        int x;
        int y;
        for (int i = 0; i < _zonedClocks.size(); i++)
        {
            x = i % numberOfColumns;
            y = i / numberOfColumns;
            
            _clocksPanel.add(_zonedClocks.get(i), GridBagConstraintsBuilder.CreateConstraint(x, y, 1.0, 1.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH));
        }
        
        _clocksPanel.revalidate();
        _clocksPanel.repaint();
    }
    
    private void removeClockMenuItemClicked(ActionEvent e){
        
        Object invokerClockPanel = _clockPopUpMenu.getInvoker();
        
        if (invokerClockPanel instanceof ZonedClockPanel)
        {
            _zonedClocks.remove((ZonedClockPanel) invokerClockPanel);
            refereshClocksPanel();
        }
        
    }
    
    private void malekAltamimiPorfolioLinkClicked(MouseEvent e){
        
        if (SwingUtilities.isLeftMouseButton(e))
        {
            try{

                Desktop.getDesktop().browse(new URI(GUIResources.malekAltamimiPortfolioLink));

            }
            catch (Exception any)
            {
                // do nothing
            }
        }
            
    }
    
    private void malekAltamimiPorfolioLinkMouseEntered(MouseEvent e){
        
        JLabel linkLable = (JLabel) e.getSource();
        
        linkLable.setForeground(new Color(50, 50, 50));
        
    }
    
    private void malekAltamimiPorfolioLinkMouseExited(MouseEvent e){
        
        JLabel linkLable = (JLabel) e.getSource();
        
        linkLable.setForeground(Color.BLACK);
        
    }

    private void fullScreenToggle_StateChanged(ItemEvent e){
        
        this.dispose();
        
        boolean isFullScreen = ((JCheckBoxMenuItem) e.getSource()).isSelected();
        
        if (isFullScreen)
        {
            _previousSize = this.getSize();
            _previousLocationOnScreen = this.getLocation();
            _previousExtendedState = this.getExtendedState();
            
            this.setUndecorated(true);
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
        else
        {
            this.setUndecorated(false);
            this.setExtendedState(_previousExtendedState);
            this.setSize(_previousSize);
            this.setLocation(_previousLocationOnScreen);
        }
        
        this.setVisible(true);
    }

    private void clockPopupMenuWillBecomeVisible(PopupMenuEvent e){
        
        _removeClockMenuItem.setEnabled(_clockPopUpMenu.getInvoker() instanceof ZonedClockPanel);
        
    }
    
    private final JPanel _clocksPanel = new JPanel();
    private final JPanel _jPnlFooter = new JPanel();
    private final JPopupMenu _clockPopUpMenu = new JPopupMenu("Clock Menu");
    private final JMenuItem _removeClockMenuItem = new JMenuItem("Remove Clock", GUIResources.removeMenuIcon);
    private final ArrayList<ZonedClockPanel> _zonedClocks = new ArrayList<>();
    
    // for full screen 
    private Dimension _previousSize = null;
    private Point _previousLocationOnScreen = null;
    private int _previousExtendedState;
    
}
