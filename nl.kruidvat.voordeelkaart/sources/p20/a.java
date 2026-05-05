package p20;

import java.util.Map;

/* JADX INFO: compiled from: BuiltInEncoding.java */
/* JADX INFO: loaded from: classes5.dex */
public class a extends c {
    public a(Map<Integer, String> map) {
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            a(entry.getKey().intValue(), entry.getValue());
        }
    }

    @Override // l20.c
    public g20.b d0() {
        throw new UnsupportedOperationException("Built-in encodings cannot be serialized");
    }
}
