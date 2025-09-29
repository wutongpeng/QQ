import java.awt.Graphics;
import java.awt.Image;

import javax.swing.JPanel;

/** *//**
 * ?????????????JPanel???????????????????????????????????????
 * ????????????????????JPanel??
 * 
 * @author 003
 */
public class JImagePane extends JPanel
{
    private static final long serialVersionUID = -8251916094895167058L;
    
    /** *//**
     * ????
     */
    public static final String CENTRE = "Centre";
    
    /** *//**
     * ???
     */
    public static final String TILED = "Tiled";

    /** *//**
     * ????
     */
    public static final String SCALED = "Scaled";

    /** *//**
     * ??????
     */
    private Image backgroundImage;
    
    /** *//**
     * ???????????
     */
    private String imageDisplayMode;

    /** *//**
     * ????????????????????????????????????????
     */
    private int modeIndex;

    /** *//**
     * ??????????????????JImagePane
     */
    public JImagePane()
    {
        this(null, CENTRE);
    }
    
    /** *//**
     * ????????????????????????????????JImagePane
     * @param image ??????
     * @param modeName ???????????
     */
    public JImagePane(Image image, String modeName)
    {
        super();
        setBackgroundImage(image);
        setImageDisplayMode(modeName);
    }
    
    /** *//**
     * ?????????
     * @param image ??????
     */
    public void setBackgroundImage(Image image)
    {
        this.backgroundImage = image;
        this.repaint();
    }

    /** *//**
     * ?????????
     * @return ??????
     */
    public Image getBackgroundImage()
    {
        return backgroundImage;
    }

    /** *//**
     * ??????????????
     * @param modeName ???????????????ImagePane.TILED  ImagePane.SCALED  ImagePane.CENTRE
     */
    public void setImageDisplayMode(String modeName)
    {
        if(modeName != null)
        {
            modeName = modeName.trim();
            
            //????
            if(modeName.equalsIgnoreCase(CENTRE))
            {
                this.imageDisplayMode = CENTRE;
                modeIndex = 0;
            }
            //???
            else if(modeName.equalsIgnoreCase(TILED))
            {
                this.imageDisplayMode = TILED;
                modeIndex = 1;
            }
            //????
            else if(modeName.equalsIgnoreCase(SCALED))
            {
                this.imageDisplayMode = SCALED;
                modeIndex = 2;
            }
            
            this.repaint();
        }
    }

    /** *//**
     * ??????????????
     * @return ?????
     */
    public String getImageDisplayMode()
    {
        return imageDisplayMode;
    }

    /** *//**
     * ???????
     * @see javax.swing.JComponent#paintComponent(Graphics)
     */
   // @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        
        //???????????????????
        if(backgroundImage != null)
        {
            int width = this.getWidth();
            int height = this.getHeight();
            int imageWidth = backgroundImage.getWidth(this);
            int imageHeight = backgroundImage.getHeight(this);

            switch(modeIndex)
            {
                //????
                case 0:
                {
                    int x = (width - imageWidth) / 2;
                    int y = (height - imageHeight) / 2;
                    g.drawImage(backgroundImage, x, y, this);
                    break;
                }
                //???
                case 1:
                {
                    for(int ix = 0; ix < width; ix += imageWidth)
                    {
                        for(int iy = 0; iy < height; iy += imageHeight)
                        {
                            g.drawImage(backgroundImage, ix, iy, this);
                        }
                    }
                    break;
                }
                //????
                case 2:
                {
                    g.drawImage(backgroundImage, 0, 0, width, height, this);
                    break;
                }
            }
        }
    }
}

