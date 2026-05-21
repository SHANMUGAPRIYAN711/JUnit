package payroll;

import java.nio.file.*;

public class WatchServiceExample {

    public static void watch()

            throws Exception {

        WatchService watcher =

                FileSystems
                        .getDefault()

                        .newWatchService();

        Path path =

                Paths.get(
                        "PayrollFolder");

        path.register(

                watcher,

                StandardWatchEventKinds
                        .ENTRY_CREATE,

                StandardWatchEventKinds
                        .ENTRY_DELETE
        );

        System.out.println(
                "Watching Folder");

        while (true) {

            WatchKey key =

                    watcher.take();

            for (
                    WatchEvent<?> event
                    :
                    key.pollEvents()) {

                System.out.println(

                        event.kind()

                                + " "

                                + event.context()
                );
            }

            key.reset();
        }
    }
}