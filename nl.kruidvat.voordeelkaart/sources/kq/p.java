package kq;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f45430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f45431b;

        /* synthetic */ a(Object obj, byte[] bArr) {
            q.l(obj);
            this.f45431b = obj;
            this.f45430a = new ArrayList();
        }

        @NonNull
        public a a(@NonNull String str, Object obj) {
            q.l(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(length + 1 + strValueOf.length());
            sb2.append(str);
            sb2.append("=");
            sb2.append(strValueOf);
            this.f45430a.add(sb2.toString());
            return this;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f45431b.getClass().getSimpleName());
            sb2.append('{');
            List list = this.f45430a;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                sb2.append((String) list.get(i11));
                if (i11 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(@NonNull Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @NonNull
    public static a c(@NonNull Object obj) {
        return new a(obj, null);
    }
}
