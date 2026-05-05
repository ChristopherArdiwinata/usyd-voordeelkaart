package kotlin;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.adyen.threeds2.R;
import f70.e1;
import f70.i;
import f70.o0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: n10.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Accessibility.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Landroid/content/Context;", "context", "Landroid/os/ParcelFileDescriptor;", "parcelFileDescriptor", "", "", "a", "(Landroid/content/Context;Landroid/os/ParcelFileDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bouquet_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2472a {

    /* JADX INFO: renamed from: n10.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Accessibility.kt */
    @f(c = "com.rizzi.bouquet.AccessibilityKt$getTextByPage$2", f = "Accessibility.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf70/o0;", "", "", "<anonymous>", "(Lf70/o0;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class C0753a extends m implements p<o0, Continuation<? super List<String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f50263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f50264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptor f50265c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0753a(Context context, ParcelFileDescriptor parcelFileDescriptor, Continuation<? super C0753a> continuation) {
            super(2, continuation);
            this.f50264b = context;
            this.f50265c = parcelFileDescriptor;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new C0753a(this.f50264b, this.f50265c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super List<String>> continuation) {
            return ((C0753a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            b.f();
            if (this.f50263a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (!c20.b.c()) {
                c20.b.b(this.f50264b);
            }
            k20.b bVarS = k20.b.s(new FileInputStream(this.f50265c.getFileDescriptor()));
            ArrayList arrayList = new ArrayList();
            z20.b bVar = new z20.b();
            int iG = bVarS.g().g();
            int i11 = 1;
            if (1 <= iG) {
                while (true) {
                    bVar.w0(i11);
                    bVar.v0(i11);
                    String strG0 = bVar.g0(bVarS);
                    s.h(strG0, "textStripper.getText(document)");
                    arrayList.add(strG0);
                    if (i11 == iG) {
                        break;
                    }
                    i11++;
                }
            }
            return arrayList;
        }
    }

    public static final Object a(Context context, ParcelFileDescriptor parcelFileDescriptor, Continuation<? super List<String>> continuation) {
        return i.g(e1.b(), new C0753a(context, parcelFileDescriptor, null), continuation);
    }
}
