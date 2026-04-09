package pu.CompareDirectories;

import static java.nio.file.FileVisitResult.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class DirectoryInfoMaker extends SimpleFileVisitor<Path>
{
public static class DirectoryInfo
{
private final String name;
private List<File> files;
public DirectoryInfo( String aName )
{
	super();
	name = aName;
	files = new ArrayList<>();
}
}
public static String expandHome( String aPath )
{
	if ( aPath.startsWith( "~" + java.io.File.separator ) )
	{
		aPath = System.getProperty( "user.home" ) + aPath.substring( 1 );
	}
	else if ( aPath.startsWith( "~" ) )
	{
		// here you can implement reading homedir of other users if you care
		throw new UnsupportedOperationException( "Home dir expansion not implemented for explicit usernames" );
	}
	return aPath;
}

private final Path startingDirectory;
private final Map<String, DirectoryInfo> directories = new HashMap<>();

private final int maxDepth = Integer.MAX_VALUE;

public DirectoryInfoMaker( String aStartingDirectory )
{
	super();
	startingDirectory = Paths.get( expandHome( aStartingDirectory ) );
}
public Map<String, DirectoryInfo> run() throws IOException
{
	Files.walkFileTree( getStartingDirectory(), Collections.EMPTY_SET, maxDepth, this );
	
	
	return directories;
}
@Override
public FileVisitResult preVisitDirectory( Path aPath, BasicFileAttributes aAttributes )
{
	String directory = aPath./*toAbsolutePath().*/toString();
	if ( directories.get( directory ) == null )
	{
		directories.put( directory, new DirectoryInfo( directory ) );
	}
	return CONTINUE;
}
@Override
public FileVisitResult postVisitDirectory( Path aPath, IOException aException ) throws IOException
{
	return CONTINUE;
}
@Override
public FileVisitResult visitFile( Path aPath, BasicFileAttributes aAttributes )
{
	String fileName = aPath.getFileName().toString();
	String directory = aPath.getParent().toString();

	DirectoryInfo directoryInfo = directories.get( directory );
	if ( directoryInfo == null )
	{
		throw new RuntimeException( "Alarm!! Direfdctory niet gevonden: " + directory );
	}
	directoryInfo.files.add( aPath.toFile() );
	return CONTINUE;
}

// If there is some error accessing the file, let the user know.
// If you don't override this method and an error occurs, an IOException is thrown.
@Override
public FileVisitResult visitFileFailed( Path aFile, IOException aException )
{
	System.err.println( "Fout in file " + aFile.toString() + " " + aException );
	return CONTINUE;
}

}
