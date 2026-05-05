package y70;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlinx.serialization.json.internal.JsonEncodingException;
import u70.l;

/* JADX INFO: compiled from: Polymorphic.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lx70/b;", "Ls70/i;", "serializer", "actualSerializer", "", "classDiscriminator", "Ll30/j0;", "b", "(Lx70/b;Ls70/i;Ls70/i;Ljava/lang/String;)V", "Lu70/l;", "kind", "c", "(Lu70/l;)V", "Lu70/f;", "json", "d", "(Lu70/f;Lx70/b;)Ljava/lang/String;", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h0 {

    /* JADX INFO: compiled from: Polymorphic.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 176)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90161a;

        static {
            int[] iArr = new int[x70.a.values().length];
            try {
                iArr[x70.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x70.a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x70.a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f90161a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(x70.b bVar, s70.i<?> iVar, s70.i<?> iVar2, String str) {
        String str2;
        if (y.i(iVar2.getDescriptor(), bVar).contains(str)) {
            String serialName = iVar.getDescriptor().getSerialName();
            String serialName2 = iVar2.getDescriptor().getSerialName();
            if (bVar.getConfiguration().getClassDiscriminatorMode() == x70.a.ALL_JSON_OBJECTS && kotlin.jvm.internal.s.e(serialName, serialName2)) {
                str2 = "in ALL_JSON_OBJECTS class discriminator mode";
            } else {
                str2 = "as base class '" + serialName + '\'';
            }
            throw new JsonEncodingException("Class '" + serialName2 + "' cannot be serialized " + str2 + " because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
        }
    }

    public static final void c(u70.l kind) {
        kotlin.jvm.internal.s.i(kind, "kind");
        if (kind instanceof l.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof u70.e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (kind instanceof u70.d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String d(u70.f fVar, x70.b json) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        kotlin.jvm.internal.s.i(json, "json");
        for (Annotation annotation : fVar.getAnnotations()) {
            if (annotation instanceof x70.e) {
                return ((x70.e) annotation).discriminator();
            }
        }
        return json.getConfiguration().getClassDiscriminator();
    }
}
