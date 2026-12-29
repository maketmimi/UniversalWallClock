package GUI;

import GUI.helpers.ComponentFactory;
import GUI.helpers.GridBagConstraintsBuilder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;


public class ZonedClockPanel extends JPanel{

    private void initializeClock(){
        
        _clock.setBorderColor(new Color(51, 70, 92));
        _clock.setHoursDashesColor(new Color(226, 232, 240));
        _clock.setMinutesDashesColor(new Color(100, 116, 139));
        _clock.setMinutesArmColor(new Color(248, 250, 252));
        _clock.setHoursArmColor(new Color(203, 213, 225));
        _clock.setSecondsArmColor(new Color(34, 211, 238));
        _clock.setCenterCircleColor(new Color(34, 211, 238));
        _clock.setBackGroundColor(new Color(17, 28, 46));
        
    }
        
    private void initializeComponents(){
        
        this.setPreferredSize(new Dimension(50, 50));
        this.setLayout(new GridBagLayout());
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (SwingUtilities.isLeftMouseButton(e) && e.getClickCount() > 1)
                    zonedClockPanelDoubleClicked();

            }
        
        });
        
        // _clock
        initializeClock();
        
        // _clockPanel
        this.add(_clockPanel, GridBagConstraintsBuilder.CreateConstraint(0, 0, 1.0, 1.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH));

        // _jLblTimeZone
        _jLblTimeZone = ComponentFactory.CreateSimpleJLable(_timeZone.toString(), Color.BLACK, JLabel.CENTER, new Font("Comic Sans MS", Font.BOLD, 15));
        this.add(_jLblTimeZone, GridBagConstraintsBuilder.CreateConstraint(0, 1, 1.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH));
    }
    
    public ZonedClockPanel(ZoneId _timeZone) {
        
        this._timeZone = _timeZone;
        
        initializeComponents();
        _clockRefreshTimer.start();
        _toolTipClockTimer.start();
    }
    
    private void zonedClockPanelDoubleClicked(){
        
        JOptionPane.showMessageDialog(this, ZonedDateTime.now(_timeZone).format(DateTimeFormatter.ofPattern(_digitalClockFormat)), "Current time in " + _timeZone.toString(), JOptionPane.INFORMATION_MESSAGE);
        
    }
    
    private void paintClockPanel(Graphics2D g2) {

        ZonedDateTime currentTime = ZonedDateTime.now(_timeZone);
        
        int clockRadius = ((_clockPanel.getWidth() < _clockPanel.getHeight() ? _clockPanel.getWidth() : _clockPanel.getHeight()) / 2) - 10;
        Point centerPoint = new Point(_clockPanel.getWidth() / 2, _clockPanel.getHeight() / 2);
        
        _clock.drawClock(g2, currentTime, clockRadius, centerPoint);
    }
    
    public void refreshClockToCurrentTime(){
        
        _clockPanel.repaint();
        
    }
    
    private void toolTipRefereshTimerAction(ActionEvent e){
        
        this.setToolTipText(ZonedDateTime.now(_timeZone).format(DateTimeFormatter.ofPattern(_digitalClockFormat)));
        
    }
    
    private void clockRefreshTimerAction(ActionEvent e){
        
        refreshClockToCurrentTime();
        
    }
    
    private final ZoneId _timeZone;
    private JLabel _jLblTimeZone;
    private final WallClock _clock = new WallClock(100, new Point(100, 100));
    private final JPanel _clockPanel = new JPanel(){
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            paintClockPanel((Graphics2D) g);
        }
    };
    private final Timer _clockRefreshTimer = new Timer(100, this::clockRefreshTimerAction);
    private final Timer _toolTipClockTimer = new Timer(1000, this::toolTipRefereshTimerAction);
    private final String _digitalClockFormat = "yyyy-MM-dd EEEE hh:mm:ss a";
    
    
}
