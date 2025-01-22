package org.example.command.util.functionInterfaces;

import org.example.net.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@FunctionalInterface
public interface NetSocket{
    void runNetIO(Context context , PrintWriter out , BufferedReader in) throws IOException;
}