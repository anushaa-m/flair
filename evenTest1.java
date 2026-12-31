import org.junit.*;


public class evenTest1 {
    @Test
    public void evenTest() {
        evenodd eo = new evenodd();
        Assert.assertTrue(eo.isEven(4));
        Assert.assertFalse(eo.isEven(5));
    } 


    @Test
    public void oddTest() {
        evenodd eo = new evenodd();
        Assert.assertTrue(eo.isOdd(5));
        Assert.assertFalse(eo.isOdd(4));
    }

    @Test
    public void zeroTest() {
        evenodd eo = new evenodd();
        Assert.assertTrue(eo.isEven(0));
        Assert.assertFalse(eo.isOdd(0));
    }

    @Test
    public void negativeTest() {
            evenodd eo = new evenodd();

            Assert.assertThrows(IllegalArgumentException.class, () -> {
                eo.isEven(-5);
    });

}
}
