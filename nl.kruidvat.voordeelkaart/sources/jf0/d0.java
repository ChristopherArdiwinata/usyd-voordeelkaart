package jf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u001aB!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u001b"}, d2 = {"Ljf0/d0;", "Lkotlin/collections/d;", "Ljf0/h;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([Ljf0/h;[I)V", "", "index", "g", "(I)Ljf0/h;", "b", "[Ljf0/h;", "h", "()[Ljf0/h;", "c", "[I", "j", "()[I", "()I", "size", "d", "a", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 extends kotlin.collections.d<h> implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h[] byteStrings;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int[] trie;

    /* JADX INFO: renamed from: jf0.d0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Options.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Ljf0/d0$a;", "", "<init>", "()V", "", "nodeOffset", "Ljf0/e;", "node", "", "byteStringOffset", "", "Ljf0/h;", "byteStrings", "fromIndex", "toIndex", "indexes", "Ll30/j0;", "a", "(JLjf0/e;ILjava/util/List;IILjava/util/List;)V", "", "Ljf0/d0;", "d", "([Ljf0/h;)Ljf0/d0;", "c", "(Ljf0/e;)J", "intCount", "okio"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long nodeOffset, e node, int byteStringOffset, List<? extends h> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) throws IOException {
            int i11;
            int i12;
            int i13;
            long j11;
            int i14 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i15 = fromIndex; i15 < toIndex; i15++) {
                if (byteStrings.get(i15).F() < i14) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            h hVar = byteStrings.get(fromIndex);
            h hVar2 = byteStrings.get(toIndex - 1);
            if (i14 == hVar.F()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i16 = fromIndex + 1;
                h hVar3 = byteStrings.get(i16);
                i11 = i16;
                i12 = iIntValue;
                hVar = hVar3;
            } else {
                i11 = fromIndex;
                i12 = -1;
            }
            if (hVar.i(i14) == hVar2.i(i14)) {
                int iMin = Math.min(hVar.F(), hVar2.F());
                int i17 = 0;
                for (int i18 = i14; i18 < iMin && hVar.i(i18) == hVar2.i(i18); i18++) {
                    i17++;
                }
                long jC = nodeOffset + c(node) + ((long) 2) + ((long) i17) + 1;
                node.writeInt(-i17);
                node.writeInt(i12);
                int i19 = i14 + i17;
                while (i14 < i19) {
                    node.writeInt(hVar.i(i14) & 255);
                    i14++;
                }
                if (i11 + 1 == toIndex) {
                    if (i19 != byteStrings.get(i11).F()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.writeInt(indexes.get(i11).intValue());
                    return;
                } else {
                    e eVar = new e();
                    node.writeInt(((int) (c(eVar) + jC)) * (-1));
                    a(jC, eVar, i19, byteStrings, i11, toIndex, indexes);
                    node.Q(eVar);
                    return;
                }
            }
            int i21 = 1;
            for (int i22 = i11 + 1; i22 < toIndex; i22++) {
                if (byteStrings.get(i22 - 1).i(i14) != byteStrings.get(i22).i(i14)) {
                    i21++;
                }
            }
            long jC2 = nodeOffset + c(node) + ((long) 2) + ((long) (i21 * 2));
            node.writeInt(i21);
            node.writeInt(i12);
            for (int i23 = i11; i23 < toIndex; i23++) {
                byte bI = byteStrings.get(i23).i(i14);
                if (i23 == i11 || bI != byteStrings.get(i23 - 1).i(i14)) {
                    node.writeInt(bI & 255);
                }
            }
            e eVar2 = new e();
            while (i11 < toIndex) {
                byte bI2 = byteStrings.get(i11).i(i14);
                int i24 = i11 + 1;
                int i25 = i24;
                while (true) {
                    if (i25 >= toIndex) {
                        i13 = toIndex;
                        break;
                    } else {
                        if (bI2 != byteStrings.get(i25).i(i14)) {
                            i13 = i25;
                            break;
                        }
                        i25++;
                    }
                }
                if (i24 == i13 && i14 + 1 == byteStrings.get(i11).F()) {
                    node.writeInt(indexes.get(i11).intValue());
                    j11 = jC2;
                } else {
                    node.writeInt(((int) (c(eVar2) + jC2)) * (-1));
                    j11 = jC2;
                    a(j11, eVar2, i14 + 1, byteStrings, i11, i13, indexes);
                }
                jC2 = j11;
                i11 = i13;
            }
            node.Q(eVar2);
        }

        static /* synthetic */ void b(Companion companion, long j11, e eVar, int i11, List list, int i12, int i13, List list2, int i14, Object obj) throws IOException {
            if ((i14 & 1) != 0) {
                j11 = 0;
            }
            companion.a(j11, eVar, (i14 & 4) != 0 ? 0 : i11, list, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? list.size() : i13, list2);
        }

        private final long c(e eVar) {
            return eVar.getSize() / ((long) 4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final jf0.d0 d(jf0.h... r17) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: jf0.d0.Companion.d(jf0.h[]):jf0.d0");
        }

        private Companion() {
        }
    }

    public /* synthetic */ d0(h[] hVarArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVarArr, iArr);
    }

    public static final d0 n(h... hVarArr) {
        return INSTANCE.d(hVarArr);
    }

    @Override // kotlin.collections.b
    /* JADX INFO: renamed from: c */
    public int getSize() {
        return this.byteStrings.length;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return f((h) obj);
        }
        return false;
    }

    public /* bridge */ boolean f(h hVar) {
        return super.contains(hVar);
    }

    @Override // kotlin.collections.d, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public h get(int index) {
        return this.byteStrings[index];
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final h[] getByteStrings() {
        return this.byteStrings;
    }

    @Override // kotlin.collections.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h) {
            return l((h) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    public /* bridge */ int l(h hVar) {
        return super.indexOf(hVar);
    }

    @Override // kotlin.collections.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h) {
            return m((h) obj);
        }
        return -1;
    }

    public /* bridge */ int m(h hVar) {
        return super.lastIndexOf(hVar);
    }

    private d0(h[] hVarArr, int[] iArr) {
        this.byteStrings = hVarArr;
        this.trie = iArr;
    }
}
