package p50;

import f40.g;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.o0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends q50.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0934a f60986g = new C0934a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f60987h = new a(1, 0, 7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f60988i = new a(new int[0]);

    /* JADX INFO: renamed from: p50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
    public static final class C0934a {
        public /* synthetic */ C0934a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(InputStream stream) {
            s.i(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            g gVar = new g(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(u.y(gVar, 10));
            Iterator<Integer> it = gVar.iterator();
            while (it.hasNext()) {
                ((o0) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrJ1 = u.j1(arrayList);
            return new a(Arrays.copyOf(iArrJ1, iArrJ1.length));
        }

        private C0934a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        s.i(numbers, "numbers");
    }

    public boolean h() {
        return f(f60987h);
    }
}
