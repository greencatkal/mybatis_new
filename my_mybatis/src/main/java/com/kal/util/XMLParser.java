package com.kal.util;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XMLParser {
    public static DbProfile parseXml(InputStream in) throws IOException,DocumentException {
        DbProfile profile = new DbProfile();
        SAXReader reader = new SAXReader();
        Document document = reader.read(in);
        Element root = document.getRootElement();
        List<Element> properties = (List<Element>)(List<?>)root.selectNodes("//property");
        for (Element element:properties){
            if ("driver".equals(element.attributeValue("name"))){
                profile.setDriver(element.attributeValue("value"));
                //System.out.println(profile.getDriver());
            }
            if ("url".equals(element.attributeValue("name"))){
                profile.setUrl(element.attributeValue("value"));
            }
            if ("username".equals(element.attributeValue("name"))){
                profile.setUsername(element.attributeValue("value"));
            }
            if ("password".equals(element.attributeValue("name"))){
                profile.setPassword(element.attributeValue("value"));
            }
        }
        List<Element> mapperList=(List<Element>)(List<?>)root.selectNodes("//mappers/mapper");
        for (Element element:mapperList){
            String path=element.attributeValue("resource");
            if (path!=null){
                //System.out.println(path);
                Map<String,Mapper> mappers=getMapper(path);
                profile.setMappers(mappers);
            }
        }
        return profile;
    }
    private static Map<String,Mapper> getMapper(String path) throws
            DocumentException {
        Map<String,Mapper> mappers=new HashMap<>();
        SAXReader reader=new SAXReader();
        Document document= reader.read(Resources.getResourceAsStream(path));
        Element root =document.getRootElement();
        //获取命名空间 com.xzit.mapper.StudentMapper
        String nameSpace=root.attributeValue("namespace");
        List<Element> selectList=(List<Element>)(List<?>)root.selectNodes("//select");
        for (Element element:selectList){
            String id=element.attributeValue("id");
            String resultType=element.attributeValue("resultType");
            String sql=element.getText();
            Mapper mapper=new Mapper();
            mapper.setClassName(resultType).setSqlStatement(sql);
            String key=nameSpace+"."+id;
            mappers.put(key,mapper);
        }
        return mappers;
    }

}
