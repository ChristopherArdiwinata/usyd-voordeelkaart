package df0;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jf0.n0;
import jf0.z;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Hpack.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u000e\u0010\b¨\u0006\u0015"}, d2 = {"Ldf0/c;", "", "<init>", "()V", "", "Ljf0/h;", "", "d", "()Ljava/util/Map;", "name", "a", "(Ljf0/h;)Ljf0/h;", "", "Ldf0/b;", "b", "[Ldf0/b;", "c", "()[Ldf0/b;", "STATIC_HEADER_TABLE", "Ljava/util/Map;", "NAME_TO_FIRST_INDEX", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f24095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final df0.b[] STATIC_HEADER_TABLE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final Map<jf0.h, Integer> NAME_TO_FIRST_INDEX;

    static {
        c cVar = new c();
        f24095a = cVar;
        df0.b bVar = new df0.b(df0.b.f24091j, "");
        jf0.h hVar = df0.b.f24088g;
        df0.b bVar2 = new df0.b(hVar, "GET");
        df0.b bVar3 = new df0.b(hVar, "POST");
        jf0.h hVar2 = df0.b.f24089h;
        df0.b bVar4 = new df0.b(hVar2, "/");
        df0.b bVar5 = new df0.b(hVar2, "/index.html");
        jf0.h hVar3 = df0.b.f24090i;
        df0.b bVar6 = new df0.b(hVar3, "http");
        df0.b bVar7 = new df0.b(hVar3, Constants.SCHEME);
        jf0.h hVar4 = df0.b.f24087f;
        STATIC_HEADER_TABLE = new df0.b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new df0.b(hVar4, "200"), new df0.b(hVar4, "204"), new df0.b(hVar4, "206"), new df0.b(hVar4, "304"), new df0.b(hVar4, "400"), new df0.b(hVar4, "404"), new df0.b(hVar4, "500"), new df0.b("accept-charset", ""), new df0.b("accept-encoding", "gzip, deflate"), new df0.b("accept-language", ""), new df0.b("accept-ranges", ""), new df0.b("accept", ""), new df0.b("access-control-allow-origin", ""), new df0.b("age", ""), new df0.b("allow", ""), new df0.b("authorization", ""), new df0.b("cache-control", ""), new df0.b("content-disposition", ""), new df0.b("content-encoding", ""), new df0.b("content-language", ""), new df0.b("content-length", ""), new df0.b("content-location", ""), new df0.b("content-range", ""), new df0.b("content-type", ""), new df0.b("cookie", ""), new df0.b("date", ""), new df0.b("etag", ""), new df0.b("expect", ""), new df0.b("expires", ""), new df0.b("from", ""), new df0.b("host", ""), new df0.b("if-match", ""), new df0.b("if-modified-since", ""), new df0.b("if-none-match", ""), new df0.b("if-range", ""), new df0.b("if-unmodified-since", ""), new df0.b("last-modified", ""), new df0.b("link", ""), new df0.b("location", ""), new df0.b("max-forwards", ""), new df0.b("proxy-authenticate", ""), new df0.b("proxy-authorization", ""), new df0.b("range", ""), new df0.b("referer", ""), new df0.b("refresh", ""), new df0.b("retry-after", ""), new df0.b("server", ""), new df0.b("set-cookie", ""), new df0.b("strict-transport-security", ""), new df0.b("transfer-encoding", ""), new df0.b("user-agent", ""), new df0.b("vary", ""), new df0.b("via", ""), new df0.b("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = cVar.d();
    }

    private c() {
    }

    private final Map<jf0.h, Integer> d() {
        df0.b[] bVarArr = STATIC_HEADER_TABLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        int length = bVarArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            df0.b[] bVarArr2 = STATIC_HEADER_TABLE;
            if (!linkedHashMap.containsKey(bVarArr2[i11].name)) {
                linkedHashMap.put(bVarArr2[i11].name, Integer.valueOf(i11));
            }
        }
        Map<jf0.h, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        s.h(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final jf0.h a(jf0.h name) throws IOException {
        s.i(name, "name");
        int iF = name.F();
        for (int i11 = 0; i11 < iF; i11++) {
            byte bI = name.i(i11);
            if (65 <= bI && bI < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.M());
            }
        }
        return name;
    }

    public final Map<jf0.h, Integer> b() {
        return NAME_TO_FIRST_INDEX;
    }

    public final df0.b[] c() {
        return STATIC_HEADER_TABLE;
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0%¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\u001d\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0019¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010/R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u0010\u0003\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00104R\u001e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u00106R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010/R\u0016\u00109\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010/R\u0016\u0010:\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/¨\u0006;"}, d2 = {"Ldf0/c$a;", "", "Ljf0/n0;", "source", "", "headerTableSizeSetting", "maxDynamicTableByteCount", "<init>", "(Ljf0/n0;II)V", "Ll30/j0;", "a", "()V", "b", "bytesToRecover", "d", "(I)I", "index", "l", "(I)V", "c", "p", "q", "nameIndex", "n", "o", "Ljf0/h;", "f", "(I)Ljf0/h;", "", "h", "(I)Z", "Ldf0/b;", "entry", "g", "(ILdf0/b;)V", "i", "()I", "", "e", "()Ljava/util/List;", "k", "firstByte", "prefixMask", "m", "(II)I", "j", "()Ljf0/h;", "I", "", "Ljava/util/List;", "headerList", "Ljf0/g;", "Ljf0/g;", "", "[Ldf0/b;", "dynamicTable", "nextHeaderIndex", "headerCount", "dynamicTableByteCount", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final List<df0.b> headerList;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final jf0.g source;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public df0.b[] dynamicTable;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private int nextHeaderIndex;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        public int dynamicTableByteCount;

        public a(n0 source, int i11, int i12) {
            s.i(source, "source");
            this.headerTableSizeSetting = i11;
            this.maxDynamicTableByteCount = i12;
            this.headerList = new ArrayList();
            this.source = z.c(source);
            this.dynamicTable = new df0.b[8];
            this.nextHeaderIndex = r2.length - 1;
        }

        private final void a() {
            int i11 = this.maxDynamicTableByteCount;
            int i12 = this.dynamicTableByteCount;
            if (i11 < i12) {
                if (i11 == 0) {
                    b();
                } else {
                    d(i12 - i11);
                }
            }
        }

        private final void b() {
            n.C(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int c(int index) {
            return this.nextHeaderIndex + 1 + index;
        }

        private final int d(int bytesToRecover) {
            int i11;
            int i12 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i11 = this.nextHeaderIndex;
                    if (length < i11 || bytesToRecover <= 0) {
                        break;
                    }
                    df0.b bVar = this.dynamicTable[length];
                    s.f(bVar);
                    int i13 = bVar.hpackSize;
                    bytesToRecover -= i13;
                    this.dynamicTableByteCount -= i13;
                    this.headerCount--;
                    i12++;
                }
                df0.b[] bVarArr = this.dynamicTable;
                System.arraycopy(bVarArr, i11 + 1, bVarArr, i11 + 1 + i12, this.headerCount);
                this.nextHeaderIndex += i12;
            }
            return i12;
        }

        private final jf0.h f(int index) throws IOException {
            if (h(index)) {
                return c.f24095a.c()[index].name;
            }
            int iC = c(index - c.f24095a.c().length);
            if (iC >= 0) {
                df0.b[] bVarArr = this.dynamicTable;
                if (iC < bVarArr.length) {
                    df0.b bVar = bVarArr[iC];
                    s.f(bVar);
                    return bVar.name;
                }
            }
            throw new IOException("Header index too large " + (index + 1));
        }

        private final void g(int index, df0.b entry) {
            this.headerList.add(entry);
            int i11 = entry.hpackSize;
            if (index != -1) {
                df0.b bVar = this.dynamicTable[c(index)];
                s.f(bVar);
                i11 -= bVar.hpackSize;
            }
            int i12 = this.maxDynamicTableByteCount;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.dynamicTableByteCount + i11) - i12);
            if (index == -1) {
                int i13 = this.headerCount + 1;
                df0.b[] bVarArr = this.dynamicTable;
                if (i13 > bVarArr.length) {
                    df0.b[] bVarArr2 = new df0.b[bVarArr.length * 2];
                    System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = bVarArr2;
                }
                int i14 = this.nextHeaderIndex;
                this.nextHeaderIndex = i14 - 1;
                this.dynamicTable[i14] = entry;
                this.headerCount++;
            } else {
                this.dynamicTable[index + c(index) + iD] = entry;
            }
            this.dynamicTableByteCount += i11;
        }

        private final boolean h(int index) {
            return index >= 0 && index <= c.f24095a.c().length - 1;
        }

        private final int i() throws IOException {
            return we0.d.d(this.source.readByte(), 255);
        }

        private final void l(int index) throws IOException {
            if (h(index)) {
                this.headerList.add(c.f24095a.c()[index]);
                return;
            }
            int iC = c(index - c.f24095a.c().length);
            if (iC >= 0) {
                df0.b[] bVarArr = this.dynamicTable;
                if (iC < bVarArr.length) {
                    List<df0.b> list = this.headerList;
                    df0.b bVar = bVarArr[iC];
                    s.f(bVar);
                    list.add(bVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (index + 1));
        }

        private final void n(int nameIndex) throws IOException {
            g(-1, new df0.b(f(nameIndex), j()));
        }

        private final void o() throws IOException {
            g(-1, new df0.b(c.f24095a.a(j()), j()));
        }

        private final void p(int index) throws IOException {
            this.headerList.add(new df0.b(f(index), j()));
        }

        private final void q() throws IOException {
            this.headerList.add(new df0.b(c.f24095a.a(j()), j()));
        }

        public final List<df0.b> e() {
            List<df0.b> listK1 = u.k1(this.headerList);
            this.headerList.clear();
            return listK1;
        }

        public final jf0.h j() throws IOException {
            int i11 = i();
            boolean z11 = (i11 & 128) == 128;
            long jM = m(i11, 127);
            if (!z11) {
                return this.source.Q0(jM);
            }
            jf0.e eVar = new jf0.e();
            j.f24245a.b(this.source, jM, eVar);
            return eVar.v0();
        }

        public final void k() throws IOException {
            while (!this.source.a1()) {
                int iD = we0.d.d(this.source.readByte(), 255);
                if (iD == 128) {
                    throw new IOException("index == 0");
                }
                if ((iD & 128) == 128) {
                    l(m(iD, 127) - 1);
                } else if (iD == 64) {
                    o();
                } else if ((iD & 64) == 64) {
                    n(m(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iM = m(iD, 31);
                    this.maxDynamicTableByteCount = iM;
                    if (iM < 0 || iM > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    q();
                } else {
                    p(m(iD, 15) - 1);
                }
            }
        }

        public final int m(int firstByte, int prefixMask) throws IOException {
            int i11 = firstByte & prefixMask;
            if (i11 < prefixMask) {
                return i11;
            }
            int i12 = 0;
            while (true) {
                int i13 = i();
                if ((i13 & 128) == 0) {
                    return prefixMask + (i13 << i12);
                }
                prefixMask += (i13 & 127) << i12;
                i12 += 7;
            }
        }

        public /* synthetic */ a(n0 n0Var, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(n0Var, i11, (i13 & 4) != 0 ? i11 : i12);
        }
    }

    /* JADX INFO: compiled from: Hpack.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001b\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010&R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u0016\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010$R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0016\u0010/\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00101\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010$¨\u00062"}, d2 = {"Ldf0/c$b;", "", "", "headerTableSizeSetting", "", "useCompression", "Ljf0/e;", "out", "<init>", "(IZLjf0/e;)V", "Ll30/j0;", "b", "()V", "bytesToRecover", "c", "(I)I", "Ldf0/b;", "entry", "d", "(Ldf0/b;)V", "a", "", "headerBlock", "g", "(Ljava/util/List;)V", "value", "prefixMask", "bits", "h", "(III)V", "Ljf0/h;", "data", "f", "(Ljf0/h;)V", "e", "(I)V", "I", "Z", "Ljf0/e;", "smallestHeaderTableSizeSetting", "emitDynamicTableSizeUpdate", "maxDynamicTableByteCount", "", "[Ldf0/b;", "dynamicTable", "nextHeaderIndex", "i", "headerCount", "j", "dynamicTableByteCount", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean useCompression;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final jf0.e out;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int smallestHeaderTableSizeSetting;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean emitDynamicTableSizeUpdate;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public df0.b[] dynamicTable;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private int nextHeaderIndex;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        public int dynamicTableByteCount;

        public b(int i11, boolean z11, jf0.e out) {
            s.i(out, "out");
            this.headerTableSizeSetting = i11;
            this.useCompression = z11;
            this.out = out;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = i11;
            this.dynamicTable = new df0.b[8];
            this.nextHeaderIndex = r2.length - 1;
        }

        private final void a() {
            int i11 = this.maxDynamicTableByteCount;
            int i12 = this.dynamicTableByteCount;
            if (i11 < i12) {
                if (i11 == 0) {
                    b();
                } else {
                    c(i12 - i11);
                }
            }
        }

        private final void b() {
            n.C(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private final int c(int bytesToRecover) {
            int i11;
            int i12 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i11 = this.nextHeaderIndex;
                    if (length < i11 || bytesToRecover <= 0) {
                        break;
                    }
                    df0.b bVar = this.dynamicTable[length];
                    s.f(bVar);
                    bytesToRecover -= bVar.hpackSize;
                    int i13 = this.dynamicTableByteCount;
                    df0.b bVar2 = this.dynamicTable[length];
                    s.f(bVar2);
                    this.dynamicTableByteCount = i13 - bVar2.hpackSize;
                    this.headerCount--;
                    i12++;
                }
                df0.b[] bVarArr = this.dynamicTable;
                System.arraycopy(bVarArr, i11 + 1, bVarArr, i11 + 1 + i12, this.headerCount);
                df0.b[] bVarArr2 = this.dynamicTable;
                int i14 = this.nextHeaderIndex;
                Arrays.fill(bVarArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.nextHeaderIndex += i12;
            }
            return i12;
        }

        private final void d(df0.b entry) {
            int i11 = entry.hpackSize;
            int i12 = this.maxDynamicTableByteCount;
            if (i11 > i12) {
                b();
                return;
            }
            c((this.dynamicTableByteCount + i11) - i12);
            int i13 = this.headerCount + 1;
            df0.b[] bVarArr = this.dynamicTable;
            if (i13 > bVarArr.length) {
                df0.b[] bVarArr2 = new df0.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = bVarArr2;
            }
            int i14 = this.nextHeaderIndex;
            this.nextHeaderIndex = i14 - 1;
            this.dynamicTable[i14] = entry;
            this.headerCount++;
            this.dynamicTableByteCount += i11;
        }

        public final void e(int headerTableSizeSetting) {
            this.headerTableSizeSetting = headerTableSizeSetting;
            int iMin = Math.min(headerTableSizeSetting, 16384);
            int i11 = this.maxDynamicTableByteCount;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            a();
        }

        public final void f(jf0.h data) throws IOException {
            s.i(data, "data");
            if (this.useCompression) {
                j jVar = j.f24245a;
                if (jVar.d(data) < data.F()) {
                    jf0.e eVar = new jf0.e();
                    jVar.c(data, eVar);
                    jf0.h hVarV0 = eVar.v0();
                    h(hVarV0.F(), 127, 128);
                    this.out.q0(hVarV0);
                    return;
                }
            }
            h(data.F(), 127, 0);
            this.out.q0(data);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void g(java.util.List<df0.b> r13) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: df0.c.b.g(java.util.List):void");
        }

        public final void h(int value, int prefixMask, int bits) {
            if (value < prefixMask) {
                this.out.writeByte(value | bits);
                return;
            }
            this.out.writeByte(bits | prefixMask);
            int i11 = value - prefixMask;
            while (i11 >= 128) {
                this.out.writeByte(128 | (i11 & 127));
                i11 >>>= 7;
            }
            this.out.writeByte(i11);
        }

        public /* synthetic */ b(int i11, boolean z11, jf0.e eVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 4096 : i11, (i12 & 2) != 0 ? true : z11, eVar);
        }
    }
}
