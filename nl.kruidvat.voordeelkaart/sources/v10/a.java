package v10;

import java.util.Map;

/* JADX INFO: compiled from: BuiltInEncoding.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends b {
    public a(Map<Integer, String> map) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            a(entry.getKey().intValue(), entry.getValue());
        }
    }
}
