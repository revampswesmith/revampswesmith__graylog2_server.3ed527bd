import org.sosy_lab.sv_benchmarks.Verifier;

import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;


public class Main {

    public static void main(String[] args) {
        testConstructor();
        testUpdateStream();
        testGetStreamById();
        testGetStreamByDescription();
    }

    public static StreamService nondetStreamService(int depth) {
        return null;
    }

    public static ScheduledExecutorService nondetScheduledExecutorService(int depth) {
        return null;
    }

    public static void testConstructor() {
        StreamService v0 = nondetStreamService(0);
        ScheduledExecutorService v1 = nondetScheduledExecutorService(0);
        StreamCacheService o = new StreamCacheService(v0, v1);
        Verifier.assume(cex_harness(o));
        StreamCacheServiceNew n = new StreamCacheServiceNew(v0, v1);
        assert(check(o, n));
//        assert(scs.consistencyCheck());
    }

    public static void testUpdateStream() {
        StreamCacheService o = nondetStreamCacheService(0);
        StreamCacheServiceNew n = nondetStreamCacheServiceNew(0);
        Verifier.assume(check(o, n));
        Stream v0 = freshNondetStream();
        o.updateStream(v0);
        Verifier.assume(cex_harness(o));
        n.updateStream(v0);
        assert(check(o, n));
    }

    private static boolean object_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        return o1.equals(o2);
    }

    public static void testGetStreamByName() {
        StreamCacheService o = nondetStreamCacheService(1);
        StreamCacheServiceNew n = nondetStreamCacheServiceNew(1);
        Verifier.assume(check(o, n));
        String v0 = nondetCombinedStrings(Verifier.nondetInt());
        Stream r1 = o.getStreamByName(v0);
        Verifier.assume(cex_harness(o));
        Stream r2 = n.getStreamByName(v0);
        assert(check(o, n));
        assert(object_equals(r1, r2));
    }

    public static void testGetStreamById() {
        StreamCacheService o = nondetStreamCacheService(1);
        StreamCacheServiceNew n = nondetStreamCacheServiceNew(1);
        Verifier.assume(check(o, n));
        String v0 = nondetCombinedStrings(Verifier.nondetInt());
        Stream r1 = o.getStreamById(v0);
        Verifier.assume(cex_harness(o));
        Stream r2 = n.getStreamById(v0);
        assert(check(o, n));
        assert(object_equals(r1, r2));
    }

    public static void testGetStreamByDescription() {
        StreamCacheService o = nondetStreamCacheService(1);
        StreamCacheServiceNew n = nondetStreamCacheServiceNew(1);
        Verifier.assume(check(o, n));
        String v0 = nondetCombinedStrings(Verifier.nondetInt());
        Stream r1 = o.getStreamByDescription(v0);
        Verifier.assume(cex_harness(o));
        Stream r2 = n.getStreamByDescription(v0);
        assert(check(o, n));
        assert(object_equals(r1, r2));
    }

    public static boolean cex_harness(StreamCacheService o) {
        StreamCacheServiceNew n = nondetStreamCacheServiceNew(2);
        return check(o, n);
    }

    public static DefaultStream generateStream() {
        return generateStream(Verifier.nondetBoolean(),
                genRandomString(Verifier.nondetInt()),
                genRandomString(Verifier.nondetInt()),
                genRandomString(Verifier.nondetInt()),
                Verifier.nondetBoolean(),
                genRandomString(Verifier.nondetInt()),
                genRandomString(Verifier.nondetInt()),
                genRandomString(Verifier.nondetInt()));
    }
    public static DefaultStream generateStream(boolean defaultStream,
                                               String title,
                                               String tile,
                                               String id,
                                               boolean disabled,
                                               String contentPack,
                                               String description,
                                               String name) {
        return new DefaultStream(defaultStream, description,
                                title, tile,
                                disabled, contentPack, id, name);
    }

    public static StreamCacheService nondetStreamCacheService(int depth) {
        StreamService v0 = nondetStreamService(depth);
        ScheduledExecutorService v1 = nondetScheduledExecutorService(depth);
        StreamCacheService r = new StreamCacheService(v0, v1);
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                Stream v2 = nondetStream();
                r.updateStream(v2);
            }
            i++;
        }
        return r;
    }

    public static StreamCacheServiceNew nondetStreamCacheServiceNew(int depth) {
        StreamService v0 = nondetStreamService(depth);
        ScheduledExecutorService v1 = nondetScheduledExecutorService(depth);
        Map<String, Stream> v2 = nondetMap_String_Stream(depth);
        Map<String, Stream> v3 = nondetMap_String_Stream(depth);
        Map<String, Stream> v4 = nondetMap_String_Stream(depth);
        return new StreamCacheServiceNew(v0, v1, v2, v3, v4);
    }

    public static DefaultStream nondetStream() {
        String v0 = nondetString(Verifier.nondetInt());
        String v1 = nondetString(Verifier.nondetInt());
        String v2 = nondetString(Verifier.nondetInt());
        String v3 = nondetString(Verifier.nondetInt());
        String v4 = nondetString(Verifier.nondetInt());
        String v5 = nondetString(Verifier.nondetInt());
        return new DefaultStream(Verifier.nondetBoolean(), v0, v1, v2,
                Verifier.nondetBoolean(), v3, v4, v5);
    }

    public static DefaultStream freshNondetStream() {
        String v0 = freshNondetString(Verifier.nondetInt());
        String v1 = nondetString(Verifier.nondetInt());
        String v2 = nondetString(Verifier.nondetInt());
        String v3 = nondetString(Verifier.nondetInt());
        String v4 = freshNondetString(Verifier.nondetInt());
        String v5 = freshNondetString(Verifier.nondetInt());
        return new DefaultStream(Verifier.nondetBoolean(), v0, v1, v2,
                Verifier.nondetBoolean(), v3, v4, v5);
    }

    public static DefaultStream nondetCombinedStream(int depth) {
        String v0 = nondetCombinedStrings(Verifier.nondetInt());
        String v1 = nondetCombinedStrings(Verifier.nondetInt());
        String v2 = nondetCombinedStrings(Verifier.nondetInt());
        String v3 = nondetCombinedStrings(Verifier.nondetInt());
        String v4 = nondetCombinedStrings(Verifier.nondetInt());
        String v5 = nondetCombinedStrings(Verifier.nondetInt());
        return new DefaultStream(Verifier.nondetBoolean(), v0, v1, v2,
                Verifier.nondetBoolean(), v3, v4, v5);
    }

    public static Map<String, Stream> nondetMap_String_Stream(int depth) {
        Map<String, Stream> r = new Map<>();
        int i = 0;
        while(i < depth) {
            if (Verifier.nondetBoolean()) {
                String v0 = nondetCombinedStrings(Verifier.nondetInt());
                Stream v1 = nondetCombinedStream(depth);
                r.put(v0, v1);
            }
            i++;
        }
        return r;
    }

    public static String nondetString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

    public static String freshNondetString(int i) {
        if (i == 0) {
            return "h";
        } else if (i == 1) {
            return "i";
        } else if (i == 2) {
            return "j";
        } else if (i == 3){
            return "k";
        } else if (i == 4) {
            return "l";
        } else if (i == 5) {
            return "m";
        } else {
            return "n";
        }
    }

    public static String nondetCombinedStrings(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else if (i == 6) {
            return "g";
        } else if (i == 7) {
            return "i";
        } else if (i == 8) {
            return "j";
        } else if (i == 9){
            return "k";
        } else if (i == 10) {
            return "l";
        } else if (i == 11) {
            return "m";
        } else {
            return "n";
        }
    }

    public static String genRandomString(int i) {
        if (i == 0) {
            return "a";
        } else if (i == 1) {
            return "b";
        } else if (i == 2) {
            return "c";
        } else if (i == 3){
            return "d";
        } else if (i == 4) {
            return "e";
        } else if (i == 5) {
            return "f";
        } else {
            return "g";
        }
    }

    public static boolean check(StreamCacheService o, StreamCacheServiceNew n) {
        if (o.streams == null
                || n.nameToStream == null
                || n.idToStream == null
                || n.descriptionToStream == null)
            return false;
        if (o.streams.size() != n.nameToStream.size()) return false;
        if (o.streams.size() != n.idToStream.size()) return false;
        if (o.streams.size() != n.descriptionToStream.size()) return false;

        for (Stream s : o.streams) {
            String description = s.getDescription();
            String name = s.getName();
            String id = s.getId();
            if (!object_equals(n.nameToStream.get(name), s)) return false;
            if (!object_equals(n.idToStream.get(id), s)) return false;
            if (!object_equals(n.descriptionToStream.get(description), s)) return false;
        }
        return true;
    }

    public static Set<Stream> generateStreamSet(DefaultStream stream1, boolean b1) {
        Set<Stream> streams = new Set<>();
        if (b1) {
            streams.add(stream1);
        }
        return streams;
    }

    public static Map<String,Stream> generateStreamMap(String s1, DefaultStream stream1,
                                                       boolean b1) {
        Map<String,Stream> streamMap = new Map<>();
        if (b1) {
            streamMap.put(s1, stream1);
        }
        return streamMap;
    }

    public static List<Stream> generateStreamList(DefaultStream stream1, DefaultStream stream2, int i) {
        List<Stream> streams = new List<>();
        if (i == 0)
            return streams;
        if (i == 1) {
            streams.add(stream1);
            return streams;
        }
//        streams.add(stream1);
//        streams.add(stream2);
        return streams;
    }
}