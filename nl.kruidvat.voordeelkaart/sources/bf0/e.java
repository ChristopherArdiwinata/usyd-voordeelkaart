package bf0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import jf0.h;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ve0.d0;
import ve0.m;
import ve0.n;
import ve0.u;
import ve0.v;
import x60.r;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u000b\u001a\u00020\n*\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a!\u0010\u001b\u001a\u00020\n*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001e\u001a\u00020\r*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!¨\u0006$"}, d2 = {"Lve0/u;", "", "headerName", "", "Lve0/h;", "a", "(Lve0/u;Ljava/lang/String;)Ljava/util/List;", "Ljf0/e;", "", "result", "Ll30/j0;", "c", "(Ljf0/e;Ljava/util/List;)V", "", "g", "(Ljf0/e;)Z", "", "prefix", "h", "(Ljf0/e;B)Z", "d", "(Ljf0/e;)Ljava/lang/String;", "e", "Lve0/n;", "Lve0/v;", "url", "headers", "f", "(Lve0/n;Lve0/v;Lve0/u;)V", "Lve0/d0;", "b", "(Lve0/d0;)Z", "Ljf0/h;", "Ljf0/h;", "QUOTED_STRING_DELIMITERS", "TOKEN_DELIMITERS", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jf0.h f10327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jf0.h f10328b;

    static {
        h.Companion companion = jf0.h.INSTANCE;
        f10327a = companion.c("\"\\");
        f10328b = companion.c("\t ,=");
    }

    public static final List<ve0.h> a(u uVar, String headerName) {
        s.i(uVar, "<this>");
        s.i(headerName, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = uVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (r.H(headerName, uVar.c(i11), true)) {
                try {
                    c(new jf0.e().f0(uVar.g(i11)), arrayList);
                } catch (EOFException e11) {
                    ef0.h.INSTANCE.g().j("Unable to parse challenge", 5, e11);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(d0 d0Var) {
        s.i(d0Var, "<this>");
        if (s.e(d0Var.getRequest().getMethod(), "HEAD")) {
            return false;
        }
        int code = d0Var.getCode();
        return (((code >= 100 && code < 200) || code == 204 || code == 304) && we0.d.v(d0Var) == -1 && !r.H("chunked", d0.E(d0Var, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bc, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void c(jf0.e r7, java.util.List<ve0.h> r8) throws java.io.EOFException {
        /*
            r0 = 0
        L1:
            r1 = r0
        L2:
            if (r1 != 0) goto Lf
            g(r7)
            java.lang.String r1 = e(r7)
            if (r1 != 0) goto Lf
            goto Lb9
        Lf:
            boolean r2 = g(r7)
            java.lang.String r3 = e(r7)
            if (r3 != 0) goto L2e
            boolean r7 = r7.a1()
            if (r7 != 0) goto L21
            goto Lb9
        L21:
            ve0.h r7 = new ve0.h
            java.util.Map r0 = kotlin.collections.r0.i()
            r7.<init>(r1, r0)
            r8.add(r7)
            return
        L2e:
            r4 = 61
            int r5 = we0.d.K(r7, r4)
            boolean r6 = g(r7)
            if (r2 != 0) goto L69
            if (r6 != 0) goto L42
            boolean r2 = r7.a1()
            if (r2 == 0) goto L69
        L42:
            ve0.h r2 = new ve0.h
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "="
            java.lang.String r3 = x60.r.L(r3, r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r4 = "singletonMap<String, Str…ek + \"=\".repeat(eqCount))"
            kotlin.jvm.internal.s.h(r3, r4)
            r2.<init>(r1, r3)
            r8.add(r2)
            goto L1
        L69:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r6 = we0.d.K(r7, r4)
            int r5 = r5 + r6
        L73:
            if (r3 != 0) goto L83
            java.lang.String r3 = e(r7)
            boolean r5 = g(r7)
            if (r5 != 0) goto Lbc
            int r5 = we0.d.K(r7, r4)
        L83:
            if (r5 == 0) goto Lbc
            r6 = 1
            if (r5 <= r6) goto L89
            goto Lb9
        L89:
            boolean r6 = g(r7)
            if (r6 == 0) goto L90
            goto Lb9
        L90:
            r6 = 34
            boolean r6 = h(r7, r6)
            if (r6 == 0) goto L9d
            java.lang.String r6 = d(r7)
            goto La1
        L9d:
            java.lang.String r6 = e(r7)
        La1:
            if (r6 != 0) goto La4
            goto Lb9
        La4:
            java.lang.Object r3 = r2.put(r3, r6)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lad
            goto Lb9
        Lad:
            boolean r3 = g(r7)
            if (r3 != 0) goto Lba
            boolean r3 = r7.a1()
            if (r3 != 0) goto Lba
        Lb9:
            return
        Lba:
            r3 = r0
            goto L73
        Lbc:
            ve0.h r4 = new ve0.h
            r4.<init>(r1, r2)
            r8.add(r4)
            r1 = r3
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: bf0.e.c(jf0.e, java.util.List):void");
    }

    private static final String d(jf0.e eVar) throws EOFException {
        if (eVar.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        jf0.e eVar2 = new jf0.e();
        while (true) {
            long jU0 = eVar.u0(f10327a);
            if (jU0 == -1) {
                return null;
            }
            if (eVar.E(jU0) == 34) {
                eVar2.c0(eVar, jU0);
                eVar.readByte();
                return eVar2.c1();
            }
            if (eVar.getSize() == jU0 + 1) {
                return null;
            }
            eVar2.c0(eVar, jU0);
            eVar.readByte();
            eVar2.c0(eVar, 1L);
        }
    }

    private static final String e(jf0.e eVar) {
        long jU0 = eVar.u0(f10328b);
        if (jU0 == -1) {
            jU0 = eVar.getSize();
        }
        if (jU0 != 0) {
            return eVar.N0(jU0);
        }
        return null;
    }

    public static final void f(n nVar, v url, u headers) {
        s.i(nVar, "<this>");
        s.i(url, "url");
        s.i(headers, "headers");
        if (nVar == n.f80842b) {
            return;
        }
        List<m> listE = m.INSTANCE.e(url, headers);
        if (listE.isEmpty()) {
            return;
        }
        nVar.b(url, listE);
    }

    private static final boolean g(jf0.e eVar) throws EOFException {
        boolean z11 = false;
        while (!eVar.a1()) {
            byte bE = eVar.E(0L);
            if (bE == 44) {
                eVar.readByte();
                z11 = true;
            } else {
                if (bE != 32 && bE != 9) {
                    break;
                }
                eVar.readByte();
            }
        }
        return z11;
    }

    private static final boolean h(jf0.e eVar, byte b11) {
        return !eVar.a1() && eVar.E(0L) == b11;
    }
}
