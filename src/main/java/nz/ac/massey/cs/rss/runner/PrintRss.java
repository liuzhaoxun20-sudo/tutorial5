package nz.ac.massey.cs.rss.runner;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

/**
 * Simple RSS reader for the tutorial assignment.
 *
 * <p>
 * This class uses the standard DOM API provided by the JDK to parse
 * an RSS 2.0 feed stored in {@code media-technology.xml} at the root of
 * the project.  For each {@code <item>} element in the feed it prints the
 * title, description, link and (if present) the publication date.  The
 * output format follows the example given in the assignment description.
 * </p>
 */
public class PrintRss {

    /**
     * Reads and prints the contents of the media-technology.xml RSS feed.
     *
     * @param args command line arguments (not used)
     * @throws Exception if an error occurs while parsing the XML
     */
    public static void main(String[] args) throws Exception {
        File feedFile = new File("media-technology.xml");
        if (!feedFile.exists()) {
            System.err.println("Cannot find media-technology.xml in the project root.");
            return;
        }

        // Create a namespace-aware DocumentBuilder
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(feedFile);
        doc.getDocumentElement().normalize();

        // Get all <item> elements
        NodeList items = doc.getElementsByTagName("item");
        for (int i = 0; i < items.getLength(); i++) {
            Element item = (Element) items.item(i);

            String title = getText(item, "title");
            String description = getText(item, "description");
            String link = getText(item, "link");
            String pubDate = getText(item, "pubDate");

            System.out.println("title: " + title);
            System.out.println("description:");
            System.out.println("    " + description);
            System.out.println();
            System.out.println("link: " + link);
            if (pubDate != null && !pubDate.isEmpty()) {
                System.out.println();
                System.out.println("pubDate: " + pubDate);
            }
            System.out.println();
        }
    }

    /**
     * Extracts the text content of the first child element with the given tag
     * name from the provided parent element.  Returns an empty string if
     * no such element exists.
     *
     * @param parent the parent element
     * @param tagName the tag name to search for
     * @return the trimmed text content, or an empty string if the element is not found
     */
    private static String getText(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list.getLength() == 0) {
            return "";
        }
        String text = list.item(0).getTextContent();
        return text == null ? "" : text.trim();
    }
}