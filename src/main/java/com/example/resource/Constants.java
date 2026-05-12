package com.example.resource;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.nio.file.Path;

@Data
@NoArgsConstructor
public class Constants {

    public static final String STORAGE_ADDRESS = "/Users/mk/Downloads/files/";

    public static final Path STORAGE_ADDRESS_PATH = Path.of(STORAGE_ADDRESS);
}
