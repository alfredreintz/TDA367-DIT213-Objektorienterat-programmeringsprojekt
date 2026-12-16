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

public class MenuView{

    private Viewport viewport;

    private final SpriteBatch batch = new SpriteBatch();
    private BitmapFont welcomeFont;
    private BitmapFont textFont;
    private ShaderProgram blurShader;

    private FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Regular.ttf"));
    private FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

    public MenuView(Viewport viewport){
        parameter.size = 50;
        welcomeFont = generator.generateFont(parameter);
	    welcomeFont.setColor(Color.BLUE);
        welcomeFont.setUseIntegerPositions(false);
        welcomeFont.getData().setScale(0.01f);

        parameter.size = 20;
        textFont = generator.generateFont(parameter);
        textFont.setColor(Color.BROWN);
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
                    // Very ugly string, stringblocks do not work in our current version of java though
                    textFont.draw(batch, "In this game, you place towers to defend yourself against slimes.\n\nTo place a tower, click on an empty square \nand then select the tower you want from the shop.\n\nSlimes will passively spawn and if they get past all your defenses, you lose.\n\nHave fun!", 0f, ModelConfig.HEIGHT_COLUMNS - 1f);
                    break;
                
                case LOSEMENU:
                    welcomeFont.draw(batch, "You lost...", 0f, ModelConfig.HEIGHT_COLUMNS);
                    textFont.draw(batch, "Press space to restart the game.", 0f, ModelConfig.HEIGHT_COLUMNS - 1f);
                    break;

            }
        batch.end();
    }
}