import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;

public class Main extends JPanel implements ActionListener {
    // Window Boundaries
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int CENTER_X = WIDTH / 2;
    private static final int CENTER_Y = HEIGHT / 2;

    // Simulation Engine Controls
    private Timer engineTimer;
    private ArrayList<PlasmaParticle> plasmaSwarm;
    private Random rand = new Random();

    // Star Lifecycle Attributes
    private double gravityStrength = 0.15;
    private double coreRadius = 180.0;
    private int fuelLevel = 100;
    private String currentElement = "Hydrogen";
    private int scoreTicks = 0;
    private boolean isGameOver = false;
    private String gameStatusMessage = "";

    public Main() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(5, 5, 15)); // Deep space void
        setFocusable(true);

        initializePlasmaSwarm(800); // Inject 800 active stellar particles

        // Bind interactive spacebar detonation trigger
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && !isGameOver) {
                    triggerFusionPulse();
                }
                if (e.getKeyCode() == KeyEvent.VK_R && isGameOver) {
                    resetSimulation();
                }
            }
        });

        // 60 FPS Simulation Framework update ticker loop (16ms cycles)
        engineTimer = new Timer(16, this);
        engineTimer.start();
    }

    private void initializePlasmaSwarm(int totalParticles) {
        plasmaSwarm = new ArrayList<>();
        for (int i = 0; i < totalParticles; i++) {
            // Generate a random particle layout cloud bounded roughly inside the perimeter radius
            double angle = rand.nextDouble() * Math.PI * 2;
            double distance = 50 + rand.nextDouble() * coreRadius;
            double px = CENTER_X + Math.cos(angle) * distance;
            double py = CENTER_Y + Math.sin(angle) * distance;
            plasmaSwarm.add(new PlasmaParticle(px, py));
        }
    }

    private void triggerFusionPulse() {
        if (fuelLevel <= 0) return;

        fuelLevel -= 4; // Deplete fuel cells per compression-relief strike
        if (fuelLevel < 0) fuelLevel = 0;

        // Core explosion mechanics: Apply an outward kinetic momentum burst to nearby matter
        for (PlasmaParticle p : plasmaSwarm) {
            double dx = p.x - CENTER_X;
            double dy = p.y - CENTER_Y;
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist < coreRadius && dist > 5) {
                // Outward blast force scales inversely to distance from center coordinate
                double blastPower = (180.0 / dist) * 2.2; 
                p.vx += (dx / dist) * blastPower;
                p.vy += (dy / dist) * blastPower;
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isGameOver) return;

        scoreTicks++;
        updateStellarEvolutionStage();

        double currentAverageRadius = 0;

        // Vector Dynamics: Apply Inward Gravity Pull vs Air-Like Drag Friction
        for (PlasmaParticle p : plasmaSwarm) {
            double dx = p.x - CENTER_X;
            double dy = p.y - CENTER_Y;
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist < 1) dist = 1;

            // Inward gravity vector pulling toward absolute stellar center point
            double pullForce = gravityStrength + (dist * 0.002); 
            p.vx -= (dx / dist) * pullForce;
            p.vy -= (dy / dist) * pullForce;

            // Viscous particle drag damping to stabilize hyper-explosions
            p.vx *= 0.95;
            p.vy *= 0.95;

            // Step individual particle positioning
            p.x += p.vx;
            p.y += p.vy;

            currentAverageRadius += dist;
        }

        currentAverageRadius /= plasmaSwarm.size();

        // Evaluate Structural Lifecycle Boundaries
        if (currentAverageRadius < 25.0) {
            isGameOver = true;
            gameStatusMessage = "💥 GRAVITATIONAL COLLAPSE! Star compressed into a Black Hole.";
        } else if (currentAverageRadius > 310.0) {
            isGameOver = true;
            gameStatusMessage = "🌌 THERMAL EXPLOSION! Core expansion ripped the star into a Supernova.";
        }
        
        repaint();
    }

    private void updateStellarEvolutionStage() {
        // Star mutates element density profiles over real time milestones
        if (scoreTicks < 400) {
            currentElement = "Hydrogen Core Fusion";
            gravityStrength = 0.16;
        } else if (scoreTicks < 900) {
            currentElement = "Helium Shell Burning";
            gravityStrength = 0.28; // Increased gravitational pull as matter gets denser
        } else if (scoreTicks < 1500) {
            currentElement = "Carbon/Oxygen Compression";
            gravityStrength = 0.42;
        } else {
            currentElement = "Iron Core Threat (🚨 CRITICAL DENSITY)";
            gravityStrength = 0.58; 
        }
    }

    private void resetSimulation() {
        fuelLevel = 100;
        scoreTicks = 0;
        gravityStrength = 0.15;
        currentElement = "Hydrogen Core Fusion";
        isGameOver = false;
        gameStatusMessage = "";
        initializePlasmaSwarm(800);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw outer threshold critical warning lines
        g2d.setColor(new Color(255, 0, 0, 40));
        g2d.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10, new float[]{5}, 0));
        g2d.drawOval(CENTER_X - 300, CENTER_Y - 300, 600, 600); // Supernova threshold boundary line
        g2d.drawOval(CENTER_X - 30, CENTER_Y - 30, 60, 60);     // Black Hole collapse perimeter

        // Dynamically color particles depending on active core phase
        Color plasmaColor;
        if (currentElement.startsWith("Hydrogen")) plasmaColor = new Color(255, 200, 50, 180); // Sun Yellow
        else if (currentElement.startsWith("Helium")) plasmaColor = new Color(255, 100, 0, 180); // Orange Flare
        else if (currentElement.startsWith("Carbon")) plasmaColor = new Color(255, 50, 150, 180); // Fusion Magenta
        else plasmaColor = new Color(0, 235, 255, 200); // Neon Cyan Iron Core

        // Draw Plasma Swarm Matter Particles
        g2d.setColor(plasmaColor);
        for (PlasmaParticle p : plasmaSwarm) {
            g2d.fillRect((int) p.x, (int) p.y, 3, 3); // Simple lightweight drawing
        }

        // Draw HUD Metrics Panels
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Monospaced", Font.BOLD, 14));
        g2d.drawString("ELEMENT MATRIX: " + currentElement, 20, 35);
        g2d.drawString("GRAVITY INTENSITY: " + String.format("%.2f", gravityStrength), 20, 60);
        g2d.drawString("TIME SURVIVED: " + (scoreTicks / 60) + "s", 20, 85);

        // Fuel Gauge Display
        g2d.drawString("REMAINING FUEL CORRIDOR:", 20, 120);
        g2d.setColor(fuelLevel > 30 ? Color.GREEN : Color.RED);
        g2d.fillRect(20, 130, fuelLevel * 2, 12);
        g2d.drawRect(20, 130, 200, 12);

        // Controls Guideline Footer
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.drawString("[SPACEBAR]: Trigger Fusion Energy Pulse Pulse | Balance core within dashed boundaries.", 20, HEIGHT - 30);

        // End Game Status Overlay Window Panel
        if (isGameOver) {
            g2d.setColor(new Color(0, 0, 0, 220));
            g2d.fillRect(0, 0, WIDTH, HEIGHT);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("SansSerif", Font.BOLD, 24));
            g2d.drawString(gameStatusMessage, WIDTH / 2 - 280, HEIGHT / 2 - 20);
            
            g2d.setFont(new Font("Monospaced", Font.PLAIN, 16));
            g2d.setColor(Color.YELLOW);
            g2d.drawString("Total Lifetime System Cycles Maintained: " + scoreTicks, WIDTH / 2 - 200, HEIGHT / 2 + 20);
            g2d.drawString("PRESS 'R' KEY TO RESTORE STAR CONDITIONS AND TRY AGAIN", WIDTH / 2 - 240, HEIGHT / 2 + 60);
        }
    }

    // Secondary Blueprint Class modeling dynamic plasma node constraints
    private static class PlasmaParticle {
        double x, y, vx = 0, vy = 0;

        public PlasmaParticle(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    // Framework Main Application Execution Driver
    public static void main(String[] args) {
        JFrame frame = new JFrame("Stellar Hydrostatic Equilibrium Sandbox");
        Main sandboxPanel = new Main();
        frame.add(sandboxPanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
