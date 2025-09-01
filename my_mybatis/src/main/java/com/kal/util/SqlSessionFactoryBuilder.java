package com.kal.util;

import org.dom4j.DocumentException;

import java.io.IOException;
import java.io.InputStream;

public class SqlSessionFactoryBuilder {
    public SqlSessionFactory build(InputStream inputStream) {
        try {
            DbProfile profile = XMLParser.parseXml(inputStream);
            return new CustomSqlSessionFactory(profile);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (DocumentException e) {
            e.printStackTrace();
        }
        return null;
    }
}
