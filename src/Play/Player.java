package Play;

public class Player {
    private String name;
    private int level;
    private float xp;
    private float xpNextLevel;

    public Player(String name, int level, float xp, float xpNextLevel) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Play.Player must have a nickname.");
        }
        if (level < 0) {
            throw new IllegalArgumentException("Play.Player's level must be higher than 0.");
        }
        if (xp < 0) {
            throw new IllegalArgumentException("Play.Player's XP mustn't be lower than 0.");
        }
        if (xpNextLevel <= 0) {
            throw new IllegalArgumentException("Next level XP must be higher than 0");
        }
        this.name = name;
        this.level = level;
        this.xp = xp;
        this.xpNextLevel = xpNextLevel;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int level) {
        if (level > 0) {
            this.level = level;
        }
    }

    public float getXp() {
        return this.xp;
    }

    public void setXp(float xp) {
        if (xp >= 0) {
            this.xp = xp;
        }
    }

    public float getXpNextLevel() {
        return this.xpNextLevel;
    }

    public void setXpNextLevel(float xpNextLevel) {
        if (xpNextLevel > 0) {
            this.xpNextLevel = xpNextLevel;
        }
    }

    public void levelUp() {
        this.level++;
        this.xp = 0;
        this.xpNextLevel *= 1.2f;
    }
}