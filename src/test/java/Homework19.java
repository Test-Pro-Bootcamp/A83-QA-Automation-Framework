import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework19 extends BaseTest {

    @Test
    public void deletePlaylist() throws InterruptedException {
        String ExpectedPlaylistDeletedMessage = "Deleted playlist \"Test Pro Playlist.\"";
        provideEmail("demo@testpro.io");
        providePassword("te$t$tudent");
        clickSubmit();
        openPlaylist();
        clickDeletedPlaylistbtn();
        Assert.assertEquals(getDeletedPlaylistMsg(), ExpectedPlaylistDeletedMessage);

    }
}