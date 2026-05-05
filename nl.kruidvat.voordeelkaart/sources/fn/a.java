package fn;

import an.PixelValidatorBody;
import android.net.Uri;
import android.util.Log;
import bn.Param;
import bn.PixelValidatorResponse;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import f70.e1;
import f70.k;
import f70.o0;
import f70.p0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.p;

/* JADX INFO: compiled from: PixelValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u0015¨\u0006\u0018"}, d2 = {"Lfn/a;", "", "<init>", "()V", "Lbn/b;", "response", "Ll30/j0;", "d", "(Lbn/b;)V", "", "c", "(Lbn/b;)Ljava/lang/String;", "", "queryMap", "e", "(Ljava/util/Map;)V", "Lcn/a;", "a", "Lcn/a;", "restClient", "b", "Ljava/lang/String;", "protocol", "path", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final cn.a restClient = new cn.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String protocol = Constants.SCHEME;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String path = "pix.gif";

    /* JADX INFO: renamed from: fn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PixelValidator.kt */
    @f(c = "com.bloomreach.discovery.pixel.validator.PixelValidator$validatePixel$1", f = "PixelValidator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 8, 0})
    static final class C0424a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f30530a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PixelValidatorBody f30532c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0424a(PixelValidatorBody pixelValidatorBody, Continuation<? super C0424a> continuation) {
            super(2, continuation);
            this.f30532c = pixelValidatorBody;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0424a(this.f30532c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0424a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f30530a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            a.this.d(a.this.restClient.b(this.f30532c));
            return j0.f45804a;
        }
    }

    private final String c(PixelValidatorResponse response) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Pixel Name: " + response.getDisplayName() + "\n\n");
        List<Param> listB = response.b();
        if (listB != null && !listB.isEmpty()) {
            sb2.append("Error in Parameters ==>");
            for (Param param : response.b()) {
                sb2.append(param.getName() + ": " + param.getValue() + "\n");
                sb2.append("Description: " + param.getDescription() + "\n\n");
            }
        }
        List<Param> listD = response.d();
        if (listD != null && !listD.isEmpty()) {
            sb2.append("Warning in Parameters ==>\n");
            for (Param param2 : response.d()) {
                sb2.append(param2.getName() + ": " + param2.getValue() + "\n");
                sb2.append("Description: " + param2.getDescription() + "\n\n");
            }
        }
        List<Param> listC = response.c();
        if (listC != null && !listC.isEmpty()) {
            sb2.append("Success Parameters ==>\n");
            for (Param param3 : response.c()) {
                sb2.append(param3.getName() + ": " + param3.getValue() + "\n");
            }
        }
        String string = sb2.toString();
        s.h(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(PixelValidatorResponse response) {
        if (response == null) {
            return;
        }
        List<Param> listB = response.b();
        if (listB != null && !listB.isEmpty()) {
            Log.v("Pixel Validator", "\n==========PIXEL VALIDATOR ERROR========= \n\n" + c(response) + " \n\n");
            return;
        }
        List<Param> listD = response.d();
        if (listD == null || listD.isEmpty()) {
            Log.v("Pixel Validator", "\n==========PIXEL VALIDATOR SUCCESS========= \n\n" + c(response) + " \n\n");
            return;
        }
        Log.v("Pixel Validator", "\n==========PIXEL VALIDATOR WARNING========= \n\n" + c(response) + " \n\n");
    }

    public final void e(Map<String, String> queryMap) {
        s.i(queryMap, "queryMap");
        Uri.Builder builderF = dn.a.f24382a.f(queryMap);
        String string = builderF.build().toString();
        s.h(string, "uriBuilder.build().toString()");
        builderF.scheme(this.protocol);
        ym.a aVar = ym.a.f90898a;
        builderF.authority(aVar.e().getPixelUrlByRegion());
        builderF.appendPath(this.path);
        String string2 = builderF.build().toString();
        s.h(string2, "uriBuilder.build().toString()");
        String str = this.protocol;
        String pixelUrlByRegion = aVar.e().getPixelUrlByRegion();
        String str2 = this.path;
        k.d(p0.a(e1.b()), null, null, new C0424a(new PixelValidatorBody(string2, str, pixelUrlByRegion, "", string, queryMap, str2, "", "/" + str2, "/" + this.path + string, u.e(this.path)), null), 3, null);
    }
}
