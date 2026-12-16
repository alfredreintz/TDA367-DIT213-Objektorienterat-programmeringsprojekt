package se.chalmers.grouop8.pvz.view.menus;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.utils.viewport.Viewport;

import se.chalmers.grouop8.pvz.model.MenuStates;
import se.chalmers.grouop8.pvz.model.ModelConfig;

/**
 * Main view class of the game
 * <p>
 *     Used to initialize all views in the game, and delegate view methods
 * </p>
 */
public class MenuView{

    private Viewport viewport;

    private final SpriteBatch batch = new SpriteBatch();
    private BitmapFont welcomeFont;
    private BitmapFont textFont;
    // private ShaderProgram blurShader; // For potential blur effect as well

    private FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Regular.ttf"));
    private FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

    public MenuView(Viewport viewport){
        parameter.size = 50;
        parameter.shadowColor = Color.BLACK;
        parameter.shadowOffsetX = 2;
        parameter.shadowOffsetY = 2;
        welcomeFont = generator.generateFont(parameter);
	    welcomeFont.setColor(Color.FOREST);
        welcomeFont.setUseIntegerPositions(false);
        welcomeFont.getData().setScale(0.01f);

        parameter.size = 20;
        parameter.shadowOffsetX = 1;
        parameter.shadowOffsetY = 1;
        textFont = generator.generateFont(parameter);
        textFont.setColor(Color.BLUE);
        textFont.setUseIntegerPositions(false);
        textFont.getData().setScale(0.01f);
        
        this.viewport = viewport;

        // To blur the background in main and lose menu, dont think it works well with our architecture though
        // blurShader = buildShader("shaders/blur.vert", "shaders/blur.frag");
        // batch.setShader(blurShader);

    }

    // To blur the background in main and lose menu, dont think it works well with our architecture though
    // private ShaderProgram buildShader(String vertexPath, String fragmentPath) {
    //     String vert = Gdx.files.internal(vertexPath).readString();
    //     String frag = Gdx.files.internal(fragmentPath).readString();
    //     ShaderProgram program = new ShaderProgram(vert, frag);
    //     if (!program.isCompiled()) {
    //         System.out.println("inte compiled");
    //         throw new GdxRuntimeException(program.getLog());
    //     }

    //     return program;
    // }


    public void render(float delta, MenuStates gameState) {
        batch.begin();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        // Can be put into separate views, but for the purposes and scope of this project at the moment I think this is a bit cleaner and nicer to work with
        if (null != gameState) switch (gameState) {
                case MAINMENU:
                    welcomeFont.draw(batch, "Welcome to Towers Vs Slimes!", 0f, ModelConfig.HEIGHT_COLUMNS);
                    // A choice here of either a long string with manually placed newlines or string concatenation, as string blocks are not supported in this project
                    // Each of these can be drawn by a textfont each as well, but in my opinion this is fine enough
                    // textFont.draw(batch, "In this game, you place towers to defend yourself against slimes.\n\nTo place a tower, click on an empty square \nand then select the tower you want from the shop.\n\nSlimes will passively spawn and if they get past all your defenses, you lose.\n\nHave fun!", 0f, ModelConfig.HEIGHT_COLUMNS - 1f);
                    
                    String explanation1 = "In this game, you place towers to defend yourself against slimes.\n\n";
                    String explanation2 = "To place a tower, click on an empty square\nand then select the tower you want from the shop.\n\n";
                    String explanation3 = "To remove a tower, right click on an existing tower.\nThis will give you back 25 gold.\n\n";
                    String explanation4 = "Slimes will passively spawn and if they get past all your defenses, you lose.\n\n";
                    String explanation5 = "Press space to start and have fun!";

                    textFont.draw(batch, explanation1 + explanation2 + explanation3 + explanation4 + explanation5, 0f, ModelConfig.HEIGHT_COLUMNS - 1f);

                    break;
                
                case LOSEMENU:
                    welcomeFont.draw(batch, "You lost...", 0f, ModelConfig.HEIGHT_COLUMNS);
                    textFont.draw(batch, "Press space to restart the game.", 0f, ModelConfig.HEIGHT_COLUMNS - 1f);
                    break;

            }
        batch.end();
    }
}