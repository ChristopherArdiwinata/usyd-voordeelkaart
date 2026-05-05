package hc;

import com.adyen.threeds2.R;
import hc.NetworkHeaders;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: CacheNetworkResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lhc/a;", "", "<init>", "()V", "Ljf0/g;", "source", "Lhc/p;", "a", "(Ljf0/g;)Lhc/p;", "response", "Ljf0/f;", "sink", "Ll30/j0;", "b", "(Lhc/p;Ljf0/f;)V", "coil-network-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f34822a = new a();

    private a() {
    }

    public final NetworkResponse a(jf0.g source) {
        int i11 = Integer.parseInt(source.s0());
        long j11 = Long.parseLong(source.s0());
        long j12 = Long.parseLong(source.s0());
        NetworkHeaders.a aVar = new NetworkHeaders.a();
        int i12 = Integer.parseInt(source.s0());
        for (int i13 = 0; i13 < i12; i13++) {
            ic.e.b(aVar, source.s0());
        }
        return new NetworkResponse(i11, j11, j12, aVar.b(), null, null, 48, null);
    }

    public final void b(NetworkResponse response, jf0.f sink) throws IOException {
        sink.M0(response.getCode()).writeByte(10);
        sink.M0(response.getRequestMillis()).writeByte(10);
        sink.M0(response.getResponseMillis()).writeByte(10);
        Set<Map.Entry<String, List<String>>> setEntrySet = response.getHeaders().b().entrySet();
        Iterator<T> it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        sink.M0(size).writeByte(10);
        for (Map.Entry<String, List<String>> entry : setEntrySet) {
            Iterator<String> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                sink.f0(entry.getKey()).f0(":").f0(it2.next()).writeByte(10);
            }
        }
    }
}
