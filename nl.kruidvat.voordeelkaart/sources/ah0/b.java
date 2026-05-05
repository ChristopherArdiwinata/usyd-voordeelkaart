package ah0;

import java.security.Key;
import zg0.d;

/* JADX INFO: loaded from: classes6.dex */
public class b extends d {
    public b(wf0.a aVar, Key key) {
        super(aVar, b(key));
    }

    private static Object b(Key key) {
        byte[] encoded = key.getEncoded();
        return encoded != null ? encoded : key;
    }
}
