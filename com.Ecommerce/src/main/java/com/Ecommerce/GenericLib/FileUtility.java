
package com.Ecommerce.GenericLib;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {

	FileInputStream file;
	Properties p;
	
	public String readDataFromProperty(String filePath,String key)
	{
		try {
			file = new FileInputStream(filePath);
			p = new Properties();
			p.load(file);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return p.getProperty(key);
	}

}
