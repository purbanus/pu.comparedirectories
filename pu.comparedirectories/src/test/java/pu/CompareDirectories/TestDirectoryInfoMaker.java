package pu.CompareDirectories;

import java.io.IOException;
import java.util.Map;

import org.junit.Test;

import static pu.CompareDirectories.DirectoryInfoMaker.*;

public class TestDirectoryInfoMaker
{
@Test
public void testDirectoryInfoMaker() throws IOException
{
	DirectoryInfoMaker directoryInfoMaker = new DirectoryInfoMaker( "~/prog" );
	Map<String, DirectoryInfo> directories = directoryInfoMaker.run();
	System.out.println( directories );
}
}
