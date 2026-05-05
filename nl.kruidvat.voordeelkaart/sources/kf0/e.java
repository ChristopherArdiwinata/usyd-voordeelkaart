package kf0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import java.util.ArrayList;
import jf0.f0;
import jf0.h;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0015\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000f\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b\"\u0014\u0010 \u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b\"\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001b\"\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001b\"\u0018\u0010&\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0003\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Ljf0/f0;", "", "o", "(Ljf0/f0;)I", "", "n", "(Ljf0/f0;)Z", "child", "normalize", "j", "(Ljf0/f0;Ljf0/f0;Z)Ljf0/f0;", "", "k", "(Ljava/lang/String;Z)Ljf0/f0;", "Ljf0/e;", "q", "(Ljf0/e;Z)Ljf0/f0;", "Ljf0/h;", "s", "(Ljava/lang/String;)Ljf0/h;", "", "r", "(B)Ljf0/h;", "slash", "p", "(Ljf0/e;Ljf0/h;)Z", "a", "Ljf0/h;", "SLASH", "b", "BACKSLASH", "c", "ANY_SLASH", "d", "DOT", "e", "DOT_DOT", "l", "indexOfLastSlash", "m", "(Ljf0/f0;)Ljf0/h;", "okio"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jf0.h f44509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jf0.h f44510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final jf0.h f44511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final jf0.h f44512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final jf0.h f44513e;

    static {
        h.Companion companion = jf0.h.INSTANCE;
        f44509a = companion.c("/");
        f44510b = companion.c("\\");
        f44511c = companion.c("/\\");
        f44512d = companion.c(".");
        f44513e = companion.c("..");
    }

    public static final f0 j(f0 f0Var, f0 child, boolean z11) {
        kotlin.jvm.internal.s.i(f0Var, "<this>");
        kotlin.jvm.internal.s.i(child, "child");
        if (child.isAbsolute() || child.q() != null) {
            return child;
        }
        jf0.h hVarM = m(f0Var);
        if (hVarM == null && (hVarM = m(child)) == null) {
            hVarM = s(f0.f42016c);
        }
        jf0.e eVar = new jf0.e();
        eVar.q0(f0Var.getBytes());
        if (eVar.getSize() > 0) {
            eVar.q0(hVarM);
        }
        eVar.q0(child.getBytes());
        return q(eVar, z11);
    }

    public static final f0 k(String str, boolean z11) {
        kotlin.jvm.internal.s.i(str, "<this>");
        return q(new jf0.e().f0(str), z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(f0 f0Var) {
        int iV = jf0.h.v(f0Var.getBytes(), f44509a, 0, 2, null);
        return iV != -1 ? iV : jf0.h.v(f0Var.getBytes(), f44510b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jf0.h m(f0 f0Var) {
        jf0.h bytes = f0Var.getBytes();
        jf0.h hVar = f44509a;
        if (jf0.h.q(bytes, hVar, 0, 2, null) != -1) {
            return hVar;
        }
        jf0.h bytes2 = f0Var.getBytes();
        jf0.h hVar2 = f44510b;
        if (jf0.h.q(bytes2, hVar2, 0, 2, null) != -1) {
            return hVar2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(f0 f0Var) {
        return f0Var.getBytes().h(f44513e) && (f0Var.getBytes().F() == 2 || f0Var.getBytes().y(f0Var.getBytes().F() + (-3), f44509a, 0, 1) || f0Var.getBytes().y(f0Var.getBytes().F() + (-3), f44510b, 0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(f0 f0Var) {
        if (f0Var.getBytes().F() == 0) {
            return -1;
        }
        if (f0Var.getBytes().i(0) == 47) {
            return 1;
        }
        if (f0Var.getBytes().i(0) == 92) {
            if (f0Var.getBytes().F() <= 2 || f0Var.getBytes().i(1) != 92) {
                return 1;
            }
            int iO = f0Var.getBytes().o(f44510b, 2);
            return iO == -1 ? f0Var.getBytes().F() : iO;
        }
        if (f0Var.getBytes().F() > 2 && f0Var.getBytes().i(1) == 58 && f0Var.getBytes().i(2) == 92) {
            char cI = (char) f0Var.getBytes().i(0);
            if ('a' <= cI && cI < '{') {
                return 3;
            }
            if ('A' <= cI && cI < '[') {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean p(jf0.e eVar, jf0.h hVar) {
        if (!kotlin.jvm.internal.s.e(hVar, f44510b) || eVar.getSize() < 2 || eVar.E(1L) != 58) {
            return false;
        }
        char cE = (char) eVar.E(0L);
        if ('a' > cE || cE >= '{') {
            return 'A' <= cE && cE < '[';
        }
        return true;
    }

    public static final f0 q(jf0.e eVar, boolean z11) throws EOFException {
        jf0.h hVar;
        jf0.h hVarQ0;
        kotlin.jvm.internal.s.i(eVar, "<this>");
        jf0.e eVar2 = new jf0.e();
        jf0.h hVarR = null;
        int i11 = 0;
        while (true) {
            if (!eVar.G(0L, f44509a)) {
                hVar = f44510b;
                if (!eVar.G(0L, hVar)) {
                    break;
                }
            }
            byte b11 = eVar.readByte();
            if (hVarR == null) {
                hVarR = r(b11);
            }
            i11++;
        }
        boolean z12 = i11 >= 2 && kotlin.jvm.internal.s.e(hVarR, hVar);
        if (z12) {
            kotlin.jvm.internal.s.f(hVarR);
            eVar2.q0(hVarR);
            eVar2.q0(hVarR);
        } else if (i11 > 0) {
            kotlin.jvm.internal.s.f(hVarR);
            eVar2.q0(hVarR);
        } else {
            long jU0 = eVar.u0(f44511c);
            if (hVarR == null) {
                hVarR = jU0 == -1 ? s(f0.f42016c) : r(eVar.E(jU0));
            }
            if (p(eVar, hVarR)) {
                if (jU0 == 2) {
                    eVar2.c0(eVar, 3L);
                } else {
                    eVar2.c0(eVar, 2L);
                }
            }
            j0 j0Var = j0.f45804a;
        }
        boolean z13 = eVar2.getSize() > 0;
        ArrayList arrayList = new ArrayList();
        while (!eVar.a1()) {
            long jU02 = eVar.u0(f44511c);
            if (jU02 == -1) {
                hVarQ0 = eVar.v0();
            } else {
                hVarQ0 = eVar.Q0(jU02);
                eVar.readByte();
            }
            jf0.h hVar2 = f44513e;
            if (kotlin.jvm.internal.s.e(hVarQ0, hVar2)) {
                if (!z13 || !arrayList.isEmpty()) {
                    if (!z11 || (!z13 && (arrayList.isEmpty() || kotlin.jvm.internal.s.e(kotlin.collections.u.E0(arrayList), hVar2)))) {
                        arrayList.add(hVarQ0);
                    } else if (!z12 || arrayList.size() != 1) {
                        kotlin.collections.u.O(arrayList);
                    }
                }
            } else if (!kotlin.jvm.internal.s.e(hVarQ0, f44512d) && !kotlin.jvm.internal.s.e(hVarQ0, jf0.h.f42025e)) {
                arrayList.add(hVarQ0);
            }
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (i12 > 0) {
                eVar2.q0(hVarR);
            }
            eVar2.q0((jf0.h) arrayList.get(i12));
        }
        if (eVar2.getSize() == 0) {
            eVar2.q0(f44512d);
        }
        return new f0(eVar2.v0());
    }

    private static final jf0.h r(byte b11) {
        if (b11 == 47) {
            return f44509a;
        }
        if (b11 == 92) {
            return f44510b;
        }
        throw new IllegalArgumentException("not a directory separator: " + ((int) b11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jf0.h s(String str) {
        if (kotlin.jvm.internal.s.e(str, "/")) {
            return f44509a;
        }
        if (kotlin.jvm.internal.s.e(str, "\\")) {
            return f44510b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
