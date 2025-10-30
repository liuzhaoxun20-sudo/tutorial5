package nz.ac.massey.cs.rss.runner;

import jakarta.xml.bind.*;
import javax.xml.namespace.QName;
import java.io.File;
import java.util.*;
import nz.ac.massey.cs.sdc.parsers.*;

public class JaxbPrintRss {
    public static void main(String[] args) throws Exception {
        File xml = new File("media-technology.xml");
        JAXBContext ctx = JAXBContext.newInstance("nz.ac.massey.cs.sdc.parsers");
        Unmarshaller um = ctx.createUnmarshaller();


        Object root = um.unmarshal(xml);
        Object value = (root instanceof JAXBElement) ? ((JAXBElement<?>)root).getValue() : root;

        Object channel = value.getClass().getMethod("getChannel").invoke(value);
        @SuppressWarnings("unchecked")
        List<Object> items = (List<Object>) channel.getClass().getMethod("getItem").invoke(channel);

        for (Object it : items) {

            String title = getText(it, "getTitle");
            String desc  = getText(it, "getDescription");
            String link  = getText(it, "getLink");
            String date  = getText(it, "getPubDate");

            System.out.println("title: " + (title == null ? "" : title));
            System.out.println("description:\n    " + (desc == null ? "" : desc));
            System.out.println("link: " + (link == null ? "" : link));
            if (date != null && !date.isBlank()) System.out.println("pubDate: " + date);
            System.out.println();
        }
    }


    private static String getText(Object bean, String getter) {
        try {
            Object v = bean.getClass().getMethod(getter).invoke(bean);
            if (v == null) return null;
            if (v instanceof JAXBElement) {
                Object val = ((JAXBElement<?>) v).getValue();
                return val == null ? null : val.toString();
            }
            return v.toString();
        } catch (Exception e) { return null; }
    }
}
