package kf0;

import com.adyen.threeds2.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import jf0.f0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljf0/k;", "Ljf0/f0;", "path", "Ljf0/j;", "c", "(Ljf0/k;Ljf0/f0;)Ljf0/j;", "", "b", "(Ljf0/k;Ljf0/f0;)Z", "dir", "mustCreate", "Ll30/j0;", "a", "(Ljf0/k;Ljf0/f0;Z)V", "okio"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final void a(jf0.k kVar, f0 dir, boolean z11) throws IOException {
        kotlin.jvm.internal.s.i(kVar, "<this>");
        kotlin.jvm.internal.s.i(dir, "dir");
        kotlin.collections.m mVar = new kotlin.collections.m();
        for (f0 f0VarK = dir; f0VarK != null && !kVar.I(f0VarK); f0VarK = f0VarK.k()) {
            mVar.addFirst(f0VarK);
        }
        if (z11 && mVar.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = mVar.iterator();
        while (it.hasNext()) {
            jf0.k.z(kVar, (f0) it.next(), false, 2, null);
        }
    }

    public static final boolean b(jf0.k kVar, f0 path) throws IOException {
        kotlin.jvm.internal.s.i(kVar, "<this>");
        kotlin.jvm.internal.s.i(path, "path");
        return kVar.b0(path) != null;
    }

    public static final jf0.j c(jf0.k kVar, f0 path) throws IOException {
        kotlin.jvm.internal.s.i(kVar, "<this>");
        kotlin.jvm.internal.s.i(path, "path");
        jf0.j jVarB0 = kVar.b0(path);
        if (jVarB0 != null) {
            return jVarB0;
        }
        throw new FileNotFoundException("no such file: " + path);
    }
}
