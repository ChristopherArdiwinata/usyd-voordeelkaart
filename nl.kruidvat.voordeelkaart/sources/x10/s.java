package x10;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NamingTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class s extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<r> f85261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<Integer, Map<Integer, Map<Integer, Map<Integer, String>>>> f85262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f85263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f85264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f85265k;

    s(g0 g0Var) {
        super(g0Var);
        this.f85263i = null;
        this.f85264j = null;
        this.f85265k = null;
    }

    private String j(int i11) {
        for (int i12 = 4; i12 >= 0; i12--) {
            String strM = m(i11, 0, i12, 0);
            if (strM != null) {
                return strM;
            }
        }
        String strM2 = m(i11, 3, 1, 1033);
        return strM2 != null ? strM2 : m(i11, 1, 0, 0);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        c0Var.d0();
        int iD0 = c0Var.d0();
        c0Var.d0();
        this.f85261g = new ArrayList(iD0);
        for (int i11 = 0; i11 < iD0; i11++) {
            r rVar = new r();
            rVar.h(g0Var, c0Var);
            this.f85261g.add(rVar);
        }
        for (r rVar2 : this.f85261g) {
            if (rVar2.g() > b()) {
                rVar2.i(null);
            } else {
                c0Var.seek(c() + 6 + ((long) (iD0 * 12)) + ((long) rVar2.g()));
                int iD = rVar2.d();
                int iC = rVar2.c();
                Charset charset = z10.b.f91334a;
                if ((iD == 3 && (iC == 0 || iC == 1)) || iD == 0) {
                    charset = z10.b.f91335b;
                } else if (iD == 2) {
                    if (iC == 0) {
                        charset = z10.b.f91337d;
                    } else if (iC == 1) {
                        charset = z10.b.f91338e;
                    }
                }
                rVar2.i(c0Var.I(rVar2.f(), charset));
            }
        }
        this.f85262h = new HashMap(this.f85261g.size());
        for (r rVar3 : this.f85261g) {
            Map<Integer, Map<Integer, Map<Integer, String>>> map = this.f85262h.get(Integer.valueOf(rVar3.b()));
            if (map == null) {
                map = new HashMap<>();
                this.f85262h.put(Integer.valueOf(rVar3.b()), map);
            }
            Map<Integer, Map<Integer, String>> map2 = map.get(Integer.valueOf(rVar3.d()));
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(Integer.valueOf(rVar3.d()), map2);
            }
            Map<Integer, String> map3 = map2.get(Integer.valueOf(rVar3.c()));
            if (map3 == null) {
                map3 = new HashMap<>();
                map2.put(Integer.valueOf(rVar3.c()), map3);
            }
            map3.put(Integer.valueOf(rVar3.a()), rVar3.e());
        }
        this.f85263i = j(1);
        this.f85264j = j(2);
        String strM = m(6, 1, 0, 0);
        this.f85265k = strM;
        if (strM == null) {
            this.f85265k = m(6, 3, 1, 1033);
        }
        String str = this.f85265k;
        if (str != null) {
            this.f85265k = str.trim();
        }
        this.f85114e = true;
    }

    public String k() {
        return this.f85263i;
    }

    public String l() {
        return this.f85264j;
    }

    public String m(int i11, int i12, int i13, int i14) {
        Map<Integer, Map<Integer, String>> map;
        Map<Integer, String> map2;
        Map<Integer, Map<Integer, Map<Integer, String>>> map3 = this.f85262h.get(Integer.valueOf(i11));
        if (map3 == null || (map = map3.get(Integer.valueOf(i12))) == null || (map2 = map.get(Integer.valueOf(i13))) == null) {
            return null;
        }
        return map2.get(Integer.valueOf(i14));
    }

    public String n() {
        return this.f85265k;
    }
}
