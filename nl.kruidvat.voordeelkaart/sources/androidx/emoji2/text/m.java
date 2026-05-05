package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final y7.b f6897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final char[] f6898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final a f6899c = new a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final Typeface f6900d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f6901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f6902b;

        private a() {
            this(1);
        }

        a a(int i11) {
            SparseArray<a> sparseArray = this.f6901a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i11);
        }

        final o b() {
            return this.f6902b;
        }

        void c(@NonNull o oVar, int i11, int i12) {
            a aVarA = a(oVar.b(i11));
            if (aVarA == null) {
                aVarA = new a();
                this.f6901a.put(oVar.b(i11), aVarA);
            }
            if (i12 > i11) {
                aVarA.c(oVar, i11 + 1, i12);
            } else {
                aVarA.f6902b = oVar;
            }
        }

        a(int i11) {
            this.f6901a = new SparseArray<>(i11);
        }
    }

    private m(@NonNull Typeface typeface, @NonNull y7.b bVar) {
        this.f6900d = typeface;
        this.f6897a = bVar;
        this.f6898b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(y7.b bVar) {
        int iK = bVar.k();
        for (int i11 = 0; i11 < iK; i11++) {
            o oVar = new o(this, i11);
            Character.toChars(oVar.f(), this.f6898b, i11 * 2);
            h(oVar);
        }
    }

    @NonNull
    public static m b(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) throws IOException {
        try {
            j7.j.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            j7.j.b();
        }
    }

    @NonNull
    public char[] c() {
        return this.f6898b;
    }

    @NonNull
    public y7.b d() {
        return this.f6897a;
    }

    int e() {
        return this.f6897a.l();
    }

    @NonNull
    a f() {
        return this.f6899c;
    }

    @NonNull
    Typeface g() {
        return this.f6900d;
    }

    void h(@NonNull o oVar) {
        n7.g.h(oVar, "emoji metadata cannot be null");
        n7.g.b(oVar.c() > 0, "invalid metadata codepoint length");
        this.f6899c.c(oVar, 0, oVar.c() - 1);
    }
}
