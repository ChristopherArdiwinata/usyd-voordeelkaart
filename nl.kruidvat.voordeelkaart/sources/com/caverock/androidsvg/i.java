package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.caverock.androidsvg.b;
import com.caverock.androidsvg.e;
import com.caverock.androidsvg.g;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SVGParser.java */
/* JADX INFO: loaded from: classes3.dex */
class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14672d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.caverock.androidsvg.g f14669a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g.j0 f14670b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14671c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14673e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f14674f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StringBuilder f14675g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14676h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private StringBuilder f14677i = null;

    /* JADX INFO: compiled from: SVGParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14679b;

        static {
            int[] iArr = new int[g.values().length];
            f14679b = iArr;
            try {
                iArr[g.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14679b[g.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14679b[g.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14679b[g.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14679b[g.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14679b[g.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14679b[g.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14679b[g.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14679b[g.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14679b[g.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14679b[g.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14679b[g.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14679b[g.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14679b[g.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14679b[g.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14679b[g.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14679b[g.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14679b[g.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f14679b[g.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14679b[g.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14679b[g.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14679b[g.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14679b[g.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14679b[g.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f14679b[g.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f14679b[g.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f14679b[g.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f14679b[g.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f14679b[g.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f14679b[g.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f14679b[g.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f14679b[g.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f14679b[g.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f14679b[g.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f14679b[g.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f14679b[g.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f14679b[g.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f14679b[g.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f14679b[g.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f14679b[g.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f14679b[g.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f14679b[g.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f14679b[g.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f14679b[g.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f14679b[g.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f14679b[g.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f14679b[g.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f14679b[g.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f14679b[g.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f14679b[g.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f14679b[g.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f14679b[g.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f14679b[g.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f14679b[g.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f14679b[g.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f14679b[g.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f14679b[g.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f14679b[g.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f14679b[g.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f14679b[g.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f14679b[g.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f14679b[g.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f14679b[g.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f14679b[g.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f14679b[g.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f14679b[g.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f14679b[g.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f14679b[g.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f14679b[g.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f14679b[g.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f14679b[g.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f14679b[g.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f14679b[g.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f14679b[g.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f14679b[g.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f14679b[g.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f14679b[g.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f14679b[g.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f14679b[g.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f14679b[g.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f14679b[g.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f14679b[g.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f14679b[g.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f14679b[g.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f14679b[g.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f14679b[g.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f14679b[g.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f14679b[g.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f14679b[g.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[h.values().length];
            f14678a = iArr2;
            try {
                iArr2[h.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f14678a[h.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f14678a[h.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f14678a[h.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f14678a[h.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f14678a[h.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f14678a[h.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f14678a[h.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f14678a[h.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f14678a[h.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f14678a[h.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f14678a[h.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f14678a[h.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f14678a[h.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f14678a[h.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f14678a[h.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f14678a[h.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f14678a[h.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f14678a[h.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f14678a[h.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f14678a[h.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f14678a[h.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f14678a[h.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f14678a[h.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f14678a[h.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f14678a[h.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f14678a[h.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f14678a[h.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f14678a[h.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f14678a[h.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f14678a[h.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, e.a> f14680a;

        static {
            HashMap map = new HashMap(10);
            f14680a = map;
            map.put("none", e.a.none);
            map.put("xMinYMin", e.a.xMinYMin);
            map.put("xMidYMin", e.a.xMidYMin);
            map.put("xMaxYMin", e.a.xMaxYMin);
            map.put("xMinYMid", e.a.xMinYMid);
            map.put("xMidYMid", e.a.xMidYMid);
            map.put("xMaxYMid", e.a.xMaxYMid);
            map.put("xMinYMax", e.a.xMinYMax);
            map.put("xMidYMax", e.a.xMidYMax);
            map.put("xMaxYMax", e.a.xMaxYMax);
        }

        static e.a a(String str) {
            return f14680a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, Integer> f14681a;

        static {
            HashMap map = new HashMap(47);
            f14681a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", -16777216);
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        static Integer a(String str) {
            return f14681a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, g.p> f14682a;

        static {
            HashMap map = new HashMap(9);
            f14682a = map;
            g.d1 d1Var = g.d1.pt;
            map.put("xx-small", new g.p(0.694f, d1Var));
            map.put("x-small", new g.p(0.833f, d1Var));
            map.put(Constants.SMALL, new g.p(10.0f, d1Var));
            map.put(Constants.MEDIUM, new g.p(12.0f, d1Var));
            map.put(Constants.LARGE, new g.p(14.4f, d1Var));
            map.put("x-large", new g.p(17.3f, d1Var));
            map.put("xx-large", new g.p(20.7f, d1Var));
            g.d1 d1Var2 = g.d1.percent;
            map.put("smaller", new g.p(83.33f, d1Var2));
            map.put("larger", new g.p(120.0f, d1Var2));
        }

        static g.p a(String str) {
            return f14682a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, Integer> f14683a;

        static {
            HashMap map = new HashMap(13);
            f14683a = map;
            Integer numValueOf = Integer.valueOf(Constants.MINIMAL_ERROR_STATUS_CODE);
            map.put(Constants.NORMAL, numValueOf);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put("100", 100);
            map.put("200", 200);
            map.put("300", 300);
            map.put("400", numValueOf);
            map.put("500", 500);
            map.put("600", 600);
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", Integer.valueOf(DescriptorProtos.Edition.EDITION_LEGACY_VALUE));
        }

        static Integer a(String str) {
            return f14683a.get(str);
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private class f extends DefaultHandler2 {
        private f() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i11, int i12) throws SAXException {
            i.this.c1(new String(cArr, i11, i12));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
            i.this.o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) throws SAXException {
            i.this.p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) throws SAXException {
            i.this.r(str, i.this.x0(new C0238i(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() throws SAXException {
            i.this.W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            i.this.X0(str, str2, str3, attributes);
        }

        /* synthetic */ f(i iVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private enum g {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map<String, g> cache = new HashMap();

        static {
            for (g gVar : values()) {
                if (gVar == CLASS) {
                    cache.put("class", gVar);
                } else if (gVar != UNSUPPORTED) {
                    cache.put(gVar.name().replace('_', '-'), gVar);
                }
            }
        }

        public static g a(String str) {
            g gVar = cache.get(str);
            return gVar != null ? gVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private enum h {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        private static final Map<String, h> cache = new HashMap();

        static {
            for (h hVar : values()) {
                if (hVar == SWITCH) {
                    cache.put("switch", hVar);
                } else if (hVar != UNSUPPORTED) {
                    cache.put(hVar.name(), hVar);
                }
            }
        }

        public static h a(String str) {
            h hVar = cache.get(str);
            return hVar != null ? hVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: renamed from: com.caverock.androidsvg.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SVGParser.java */
    static class C0238i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f14703a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14705c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f14704b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.caverock.androidsvg.d f14706d = new com.caverock.androidsvg.d();

        C0238i(String str) {
            this.f14705c = 0;
            String strTrim = str.trim();
            this.f14703a = strTrim;
            this.f14705c = strTrim.length();
        }

        void A() {
            while (true) {
                int i11 = this.f14704b;
                if (i11 >= this.f14705c || !k(this.f14703a.charAt(i11))) {
                    return;
                } else {
                    this.f14704b++;
                }
            }
        }

        int a() {
            int i11 = this.f14704b;
            int i12 = this.f14705c;
            if (i11 == i12) {
                return -1;
            }
            int i13 = i11 + 1;
            this.f14704b = i13;
            if (i13 < i12) {
                return this.f14703a.charAt(i13);
            }
            return -1;
        }

        String b() {
            int i11 = this.f14704b;
            while (!h() && !k(this.f14703a.charAt(this.f14704b))) {
                this.f14704b++;
            }
            String strSubstring = this.f14703a.substring(i11, this.f14704b);
            this.f14704b = i11;
            return strSubstring;
        }

        Boolean c(Object obj) {
            if (obj == null) {
                return null;
            }
            z();
            return m();
        }

        float d(float f11) {
            if (Float.isNaN(f11)) {
                return Float.NaN;
            }
            z();
            return n();
        }

        float e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            z();
            return n();
        }

        boolean f(char c11) {
            int i11 = this.f14704b;
            boolean z11 = i11 < this.f14705c && this.f14703a.charAt(i11) == c11;
            if (z11) {
                this.f14704b++;
            }
            return z11;
        }

        boolean g(String str) {
            int length = str.length();
            int i11 = this.f14704b;
            boolean z11 = i11 <= this.f14705c - length && this.f14703a.substring(i11, i11 + length).equals(str);
            if (z11) {
                this.f14704b += length;
            }
            return z11;
        }

        boolean h() {
            return this.f14704b == this.f14705c;
        }

        boolean i() {
            int i11 = this.f14704b;
            if (i11 == this.f14705c) {
                return false;
            }
            char cCharAt = this.f14703a.charAt(i11);
            if (cCharAt < 'a' || cCharAt > 'z') {
                return cCharAt >= 'A' && cCharAt <= 'Z';
            }
            return true;
        }

        boolean j(int i11) {
            return i11 == 10 || i11 == 13;
        }

        boolean k(int i11) {
            return i11 == 32 || i11 == 10 || i11 == 13 || i11 == 9;
        }

        Integer l() {
            int i11 = this.f14704b;
            if (i11 == this.f14705c) {
                return null;
            }
            String str = this.f14703a;
            this.f14704b = i11 + 1;
            return Integer.valueOf(str.charAt(i11));
        }

        Boolean m() {
            int i11 = this.f14704b;
            if (i11 == this.f14705c) {
                return null;
            }
            char cCharAt = this.f14703a.charAt(i11);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f14704b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        float n() {
            float fB = this.f14706d.b(this.f14703a, this.f14704b, this.f14705c);
            if (!Float.isNaN(fB)) {
                this.f14704b = this.f14706d.a();
            }
            return fB;
        }

        String o() {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            int iCharAt = this.f14703a.charAt(i11);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = a();
            }
            int i12 = this.f14704b;
            while (k(iCharAt)) {
                iCharAt = a();
            }
            if (iCharAt == 40) {
                this.f14704b++;
                return this.f14703a.substring(i11, i12);
            }
            this.f14704b = i11;
            return null;
        }

        g.p p() {
            float fN = n();
            if (Float.isNaN(fN)) {
                return null;
            }
            g.d1 d1VarV = v();
            return d1VarV == null ? new g.p(fN, g.d1.px) : new g.p(fN, d1VarV);
        }

        String q() {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            char cCharAt = this.f14703a.charAt(i11);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iA = a();
            while (iA != -1 && iA != cCharAt) {
                iA = a();
            }
            if (iA == -1) {
                this.f14704b = i11;
                return null;
            }
            int i12 = this.f14704b;
            this.f14704b = i12 + 1;
            return this.f14703a.substring(i11 + 1, i12);
        }

        String r() {
            return t(' ', false);
        }

        String s(char c11) {
            return t(c11, false);
        }

        String t(char c11, boolean z11) {
            if (h()) {
                return null;
            }
            char cCharAt = this.f14703a.charAt(this.f14704b);
            if ((!z11 && k(cCharAt)) || cCharAt == c11) {
                return null;
            }
            int i11 = this.f14704b;
            int iA = a();
            while (iA != -1 && iA != c11 && (z11 || !k(iA))) {
                iA = a();
            }
            return this.f14703a.substring(i11, this.f14704b);
        }

        String u(char c11) {
            return t(c11, true);
        }

        g.d1 v() {
            if (h()) {
                return null;
            }
            if (this.f14703a.charAt(this.f14704b) == '%') {
                this.f14704b++;
                return g.d1.percent;
            }
            int i11 = this.f14704b;
            if (i11 > this.f14705c - 2) {
                return null;
            }
            try {
                g.d1 d1VarValueOf = g.d1.valueOf(this.f14703a.substring(i11, i11 + 2).toLowerCase(Locale.US));
                this.f14704b += 2;
                return d1VarValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        String w() {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            char cCharAt = this.f14703a.charAt(i11);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f14704b = i11;
                return null;
            }
            int iA = a();
            while (true) {
                if ((iA < 65 || iA > 90) && (iA < 97 || iA > 122)) {
                    break;
                }
                iA = a();
            }
            return this.f14703a.substring(i11, this.f14704b);
        }

        float x() {
            z();
            float fB = this.f14706d.b(this.f14703a, this.f14704b, this.f14705c);
            if (!Float.isNaN(fB)) {
                this.f14704b = this.f14706d.a();
            }
            return fB;
        }

        String y() {
            if (h()) {
                return null;
            }
            int i11 = this.f14704b;
            this.f14704b = this.f14705c;
            return this.f14703a.substring(i11);
        }

        boolean z() {
            A();
            int i11 = this.f14704b;
            if (i11 == this.f14705c || this.f14703a.charAt(i11) != ',') {
                return false;
            }
            this.f14704b++;
            A();
            return true;
        }
    }

    /* JADX INFO: compiled from: SVGParser.java */
    private class j implements Attributes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private XmlPullParser f14707a;

        public j(XmlPullParser xmlPullParser) {
            this.f14707a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f14707a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i11) {
            return this.f14707a.getAttributeName(i11);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i11) {
            String attributeName = this.f14707a.getAttributeName(i11);
            if (this.f14707a.getAttributePrefix(i11) == null) {
                return attributeName;
            }
            return this.f14707a.getAttributePrefix(i11) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i11) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i11) {
            return this.f14707a.getAttributeNamespace(i11);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i11) {
            return this.f14707a.getAttributeValue(i11);
        }
    }

    i() {
    }

    private void A(g.d dVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()]) {
                case 12:
                    dVar.f14473o = o0(strTrim);
                    break;
                case 13:
                    dVar.f14474p = o0(strTrim);
                    break;
                case 14:
                    g.p pVarO0 = o0(strTrim);
                    dVar.f14475q = pVarO0;
                    if (pVarO0.j()) {
                        throw new SVGParseException("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    private static Set<String> A0(String str) {
        C0238i c0238i = new C0238i(str);
        HashSet hashSet = new HashSet();
        while (!c0238i.h()) {
            hashSet.add(c0238i.r());
            c0238i.A();
        }
        return hashSet;
    }

    private void B(g.e eVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    eVar.f14485p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute clipPathUnits");
                    }
                    eVar.f14485p = Boolean.TRUE;
                }
            }
        }
    }

    private static g.p[] B0(String str) {
        g.p pVarP;
        C0238i c0238i = new C0238i(str);
        c0238i.A();
        if (c0238i.h() || (pVarP = c0238i.p()) == null || pVarP.j()) {
            return null;
        }
        float fA = pVarP.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVarP);
        while (!c0238i.h()) {
            c0238i.z();
            g.p pVarP2 = c0238i.p();
            if (pVarP2 == null || pVarP2.j()) {
                return null;
            }
            arrayList.add(pVarP2);
            fA += pVarP2.a();
        }
        if (fA == 0.0f) {
            return null;
        }
        return (g.p[]) arrayList.toArray(new g.p[arrayList.size()]);
    }

    private void C(g.g0 g0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()]) {
                case 21:
                    g0Var.e(z0(strTrim));
                    break;
                case 22:
                    g0Var.k(strTrim);
                    break;
                case 23:
                    g0Var.h(F0(strTrim));
                    break;
                case 24:
                    g0Var.j(A0(strTrim));
                    break;
                case 25:
                    List<String> listI0 = i0(strTrim);
                    g0Var.c(listI0 != null ? new HashSet(listI0) : new HashSet(0));
                    break;
            }
        }
    }

    private static g.e0.c C0(String str) {
        if ("butt".equals(str)) {
            return g.e0.c.Butt;
        }
        if ("round".equals(str)) {
            return g.e0.c.Round;
        }
        if ("square".equals(str)) {
            return g.e0.c.Square;
        }
        return null;
    }

    private void D(g.l0 l0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String qName = attributes.getQName(i11);
            if (qName.equals("id") || qName.equals("xml:id")) {
                l0Var.f14546c = attributes.getValue(i11).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i11).trim();
                if ("default".equals(strTrim)) {
                    l0Var.f14547d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        l0Var.f14547d = Boolean.TRUE;
                        return;
                    }
                    throw new SVGParseException("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    private static g.e0.d D0(String str) {
        if ("miter".equals(str)) {
            return g.e0.d.Miter;
        }
        if ("round".equals(str)) {
            return g.e0.d.Round;
        }
        if ("bevel".equals(str)) {
            return g.e0.d.Bevel;
        }
        return null;
    }

    private void E(g.i iVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()]) {
                case 10:
                    g.p pVarO0 = o0(strTrim);
                    iVar.f14532q = pVarO0;
                    if (pVarO0.j()) {
                        throw new SVGParseException("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    g.p pVarO02 = o0(strTrim);
                    iVar.f14533r = pVarO02;
                    if (pVarO02.j()) {
                        throw new SVGParseException("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    iVar.f14530o = o0(strTrim);
                    break;
                case 13:
                    iVar.f14531p = o0(strTrim);
                    break;
            }
        }
    }

    private static void E0(g.l0 l0Var, String str) {
        C0238i c0238i = new C0238i(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strS = c0238i.s(':');
            c0238i.A();
            if (!c0238i.f(':')) {
                return;
            }
            c0238i.A();
            String strU = c0238i.u(';');
            if (strU == null) {
                return;
            }
            c0238i.A();
            if (c0238i.h() || c0238i.f(';')) {
                if (l0Var.f14549f == null) {
                    l0Var.f14549f = new g.e0();
                }
                S0(l0Var.f14549f, strS, strU);
                c0238i.A();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void F(com.caverock.androidsvg.g.j r5, org.xml.sax.Attributes r6) throws com.caverock.androidsvg.SVGParseException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L90
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.i.a.f14679b
            java.lang.String r3 = r6.getLocalName(r0)
            com.caverock.androidsvg.i$g r3 = com.caverock.androidsvg.i.g.a(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 6
            if (r2 == r3) goto L72
            switch(r2) {
                case 32: goto L50;
                case 33: goto L49;
                case 34: goto L26;
                default: goto L25;
            }
        L25:
            goto L8c
        L26:
            com.caverock.androidsvg.g$k r2 = com.caverock.androidsvg.g.k.valueOf(r1)     // Catch: java.lang.IllegalArgumentException -> L2d
            r5.f14542k = r2     // Catch: java.lang.IllegalArgumentException -> L2d
            goto L8c
        L2d:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Invalid spreadMethod attribute. \""
            r6.append(r0)
            r6.append(r1)
            java.lang.String r0 = "\" is not a valid value."
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L49:
            android.graphics.Matrix r1 = r4.J0(r1)
            r5.f14541j = r1
            goto L8c
        L50:
            java.lang.String r2 = "objectBoundingBox"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L5d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.f14540i = r1
            goto L8c
        L5d:
            java.lang.String r2 = "userSpaceOnUse"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.f14540i = r1
            goto L8c
        L6a:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid value for attribute gradientUnits"
            r5.<init>(r6)
            throw r5
        L72:
            java.lang.String r2 = ""
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L8a
            java.lang.String r2 = "http://www.w3.org/1999/xlink"
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L8c
        L8a:
            r5.f14543l = r1
        L8c:
            int r0 = r0 + 1
            goto L1
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.i.F(com.caverock.androidsvg.g$j, org.xml.sax.Attributes):void");
    }

    private static Set<String> F0(String str) {
        C0238i c0238i = new C0238i(str);
        HashSet hashSet = new HashSet();
        while (!c0238i.h()) {
            String strR = c0238i.r();
            int iIndexOf = strR.indexOf(45);
            if (iIndexOf != -1) {
                strR = strR.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strR, "", "").getLanguage());
            c0238i.A();
        }
        return hashSet;
    }

    private void G(g.o oVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                oVar.f14559q = o0(strTrim);
            } else if (i12 == 2) {
                oVar.f14560r = o0(strTrim);
            } else if (i12 == 3) {
                g.p pVarO0 = o0(strTrim);
                oVar.f14561s = pVarO0;
                if (pVarO0.j()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                g.p pVarO02 = o0(strTrim);
                oVar.f14562t = pVarO02;
                if (pVarO02.j()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i12 != 6) {
                if (i12 == 7) {
                    w0(oVar, strTrim);
                }
            } else if ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                oVar.f14558p = strTrim;
            }
        }
    }

    private static g.e0.f G0(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return g.e0.f.Middle;
            case "end":
                return g.e0.f.End;
            case "start":
                return g.e0.f.Start;
            default:
                return null;
        }
    }

    private void H(g.q qVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()]) {
                case 15:
                    qVar.f14567o = o0(strTrim);
                    break;
                case 16:
                    qVar.f14568p = o0(strTrim);
                    break;
                case 17:
                    qVar.f14569q = o0(strTrim);
                    break;
                case 18:
                    qVar.f14570r = o0(strTrim);
                    break;
            }
        }
    }

    private static g.e0.EnumC0235g H0(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return g.e0.EnumC0235g.LineThrough;
            case "underline":
                return g.e0.EnumC0235g.Underline;
            case "none":
                return g.e0.EnumC0235g.None;
            case "blink":
                return g.e0.EnumC0235g.Blink;
            case "overline":
                return g.e0.EnumC0235g.Overline;
            default:
                return null;
        }
    }

    private void I(g.m0 m0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()]) {
                case 15:
                    m0Var.f14552m = o0(strTrim);
                    break;
                case 16:
                    m0Var.f14553n = o0(strTrim);
                    break;
                case 17:
                    m0Var.f14554o = o0(strTrim);
                    break;
                case 18:
                    m0Var.f14555p = o0(strTrim);
                    break;
            }
        }
    }

    private static g.e0.h I0(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return g.e0.h.LTR;
        }
        if (str.equals("rtl")) {
            return g.e0.h.RTL;
        }
        return null;
    }

    private void J(g.r rVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()]) {
                case 26:
                    rVar.f14577r = o0(strTrim);
                    break;
                case 27:
                    rVar.f14578s = o0(strTrim);
                    break;
                case 28:
                    g.p pVarO0 = o0(strTrim);
                    rVar.f14579t = pVarO0;
                    if (pVarO0.j()) {
                        throw new SVGParseException("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    g.p pVarO02 = o0(strTrim);
                    rVar.f14580u = pVarO02;
                    if (pVarO02.j()) {
                        throw new SVGParseException("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new SVGParseException("Invalid value for attribute markerUnits");
                        }
                        rVar.f14576q = true;
                    } else {
                        rVar.f14576q = false;
                    }
                    break;
                case 31:
                    if ("auto".equals(strTrim)) {
                        rVar.f14581v = Float.valueOf(Float.NaN);
                    } else {
                        rVar.f14581v = Float.valueOf(f0(strTrim));
                    }
                    break;
            }
        }
    }

    private Matrix J0(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        C0238i c0238i = new C0238i(str);
        c0238i.A();
        while (!c0238i.h()) {
            String strO = c0238i.o();
            if (strO == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: " + str);
            }
            switch (strO) {
                case "matrix":
                    c0238i.A();
                    float fN = c0238i.n();
                    c0238i.z();
                    float fN2 = c0238i.n();
                    c0238i.z();
                    float fN3 = c0238i.n();
                    c0238i.z();
                    float fN4 = c0238i.n();
                    c0238i.z();
                    float fN5 = c0238i.n();
                    c0238i.z();
                    float fN6 = c0238i.n();
                    c0238i.A();
                    if (Float.isNaN(fN6) || !c0238i.f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fN, fN3, fN5, fN2, fN4, fN6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    c0238i.A();
                    float fN7 = c0238i.n();
                    float fX = c0238i.x();
                    float fX2 = c0238i.x();
                    c0238i.A();
                    if (Float.isNaN(fN7) || !c0238i.f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fX)) {
                        matrix.preRotate(fN7);
                    } else {
                        if (Float.isNaN(fX2)) {
                            throw new SVGParseException("Invalid transform list: " + str);
                        }
                        matrix.preRotate(fN7, fX, fX2);
                    }
                    break;
                    break;
                case "scale":
                    c0238i.A();
                    float fN8 = c0238i.n();
                    float fX3 = c0238i.x();
                    c0238i.A();
                    if (Float.isNaN(fN8) || !c0238i.f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fX3)) {
                        matrix.preScale(fN8, fX3);
                    } else {
                        matrix.preScale(fN8, fN8);
                    }
                    break;
                    break;
                case "skewX":
                    c0238i.A();
                    float fN9 = c0238i.n();
                    c0238i.A();
                    if (Float.isNaN(fN9) || !c0238i.f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fN9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    c0238i.A();
                    float fN10 = c0238i.n();
                    c0238i.A();
                    if (Float.isNaN(fN10) || !c0238i.f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fN10)));
                    break;
                    break;
                case "translate":
                    c0238i.A();
                    float fN11 = c0238i.n();
                    float fX4 = c0238i.x();
                    c0238i.A();
                    if (Float.isNaN(fN11) || !c0238i.f(')')) {
                        throw new SVGParseException("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fX4)) {
                        matrix.preTranslate(fN11, fX4);
                    } else {
                        matrix.preTranslate(fN11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException("Invalid transform list fn: " + strO + ")");
            }
            if (c0238i.h()) {
                return matrix;
            }
            c0238i.z();
        }
        return matrix;
    }

    private void K(g.s sVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                sVar.f14585q = o0(strTrim);
            } else if (i12 == 2) {
                sVar.f14586r = o0(strTrim);
            } else if (i12 == 3) {
                g.p pVarO0 = o0(strTrim);
                sVar.f14587s = pVarO0;
                if (pVarO0.j()) {
                    throw new SVGParseException("Invalid <mask> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                g.p pVarO02 = o0(strTrim);
                sVar.f14588t = pVarO02;
                if (pVarO02.j()) {
                    throw new SVGParseException("Invalid <mask> element. height cannot be negative");
                }
            } else if (i12 != 43) {
                if (i12 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    sVar.f14584p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SVGParseException("Invalid value for attribute maskContentUnits");
                    }
                    sVar.f14584p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                sVar.f14583o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new SVGParseException("Invalid value for attribute maskUnits");
                }
                sVar.f14583o = Boolean.TRUE;
            }
        }
    }

    private void K0(InputStream inputStream) throws SVGParseException {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            f fVar = new f(this, null);
            xMLReader.setContentHandler(fVar);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", fVar);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e11) {
            throw new SVGParseException("Stream error", e11);
        } catch (ParserConfigurationException e12) {
            throw new SVGParseException("XML parser problem", e12);
        } catch (SAXException e13) {
            throw new SVGParseException("SVG parse error", e13);
        }
    }

    private void L(g.v vVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 8) {
                vVar.f14593o = u0(strTrim);
            } else if (i12 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(f0(strTrim));
                vVar.f14594p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new SVGParseException("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    private void L0(InputStream inputStream, boolean z11) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                j jVar = new j(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        C0238i c0238i = new C0238i(xmlPullParserNewPullParser.getText());
                        r(c0238i.r(), x0(c0238i));
                    } else if (eventType == 10) {
                        if (z11 && this.f14669a.m() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, jVar);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        c1(xmlPullParserNewPullParser.getText());
                    }
                }
                o();
            } catch (IOException e11) {
                throw new SVGParseException("Stream error", e11);
            }
        } catch (XmlPullParserException e12) {
            throw new SVGParseException("XML parser problem", e12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cf, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void M(com.caverock.androidsvg.g.y r6, org.xml.sax.Attributes r7) throws com.caverock.androidsvg.SVGParseException {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.i.M(com.caverock.androidsvg.g$y, org.xml.sax.Attributes):void");
    }

    private static g.e0.i M0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return g.e0.i.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return g.e0.i.NonScalingStroke;
        }
        return null;
    }

    private void N(g.z zVar, Attributes attributes, String str) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            if (g.a(attributes.getLocalName(i11)) == g.points) {
                C0238i c0238i = new C0238i(attributes.getValue(i11));
                ArrayList arrayList = new ArrayList();
                c0238i.A();
                while (!c0238i.h()) {
                    float fN = c0238i.n();
                    if (Float.isNaN(fN)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    c0238i.z();
                    float fN2 = c0238i.n();
                    if (Float.isNaN(fN2)) {
                        throw new SVGParseException("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    c0238i.z();
                    arrayList.add(Float.valueOf(fN));
                    arrayList.add(Float.valueOf(fN2));
                }
                zVar.f14609o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    zVar.f14609o[i12] = ((Float) it.next()).floatValue();
                    i12++;
                }
            }
        }
    }

    private static g.b N0(String str) throws SVGParseException {
        C0238i c0238i = new C0238i(str);
        c0238i.A();
        float fN = c0238i.n();
        c0238i.z();
        float fN2 = c0238i.n();
        c0238i.z();
        float fN3 = c0238i.n();
        c0238i.z();
        float fN4 = c0238i.n();
        if (Float.isNaN(fN) || Float.isNaN(fN2) || Float.isNaN(fN3) || Float.isNaN(fN4)) {
            throw new SVGParseException("Invalid viewBox definition - should have four numbers");
        }
        if (fN3 < 0.0f) {
            throw new SVGParseException("Invalid viewBox. width cannot be negative");
        }
        if (fN4 >= 0.0f) {
            return new g.b(fN, fN2, fN3, fN4);
        }
        throw new SVGParseException("Invalid viewBox. height cannot be negative");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void O(com.caverock.androidsvg.g.q0 r5, org.xml.sax.Attributes r6) throws com.caverock.androidsvg.SVGParseException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L5e
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.i.a.f14679b
            java.lang.String r3 = r6.getLocalName(r0)
            com.caverock.androidsvg.i$g r3 = com.caverock.androidsvg.i.g.a(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 35
            if (r2 == r3) goto L55
            r3 = 36
            if (r2 == r3) goto L4e
            switch(r2) {
                case 12: goto L47;
                case 13: goto L40;
                case 14: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L5b
        L2b:
            com.caverock.androidsvg.g$p r1 = o0(r1)
            r5.f14573o = r1
            boolean r1 = r1.j()
            if (r1 != 0) goto L38
            goto L5b
        L38:
            com.caverock.androidsvg.SVGParseException r5 = new com.caverock.androidsvg.SVGParseException
            java.lang.String r6 = "Invalid <radialGradient> element. r cannot be negative"
            r5.<init>(r6)
            throw r5
        L40:
            com.caverock.androidsvg.g$p r1 = o0(r1)
            r5.f14572n = r1
            goto L5b
        L47:
            com.caverock.androidsvg.g$p r1 = o0(r1)
            r5.f14571m = r1
            goto L5b
        L4e:
            com.caverock.androidsvg.g$p r1 = o0(r1)
            r5.f14575q = r1
            goto L5b
        L55:
            com.caverock.androidsvg.g$p r1 = o0(r1)
            r5.f14574p = r1
        L5b:
            int r0 = r0 + 1
            goto L1
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.i.O(com.caverock.androidsvg.g$q0, org.xml.sax.Attributes):void");
    }

    private void O0(Attributes attributes) throws SVGParseException {
        l("<path>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.v vVar = new g.v();
        vVar.f14556a = this.f14669a;
        vVar.f14557b = this.f14670b;
        D(vVar, attributes);
        S(vVar, attributes);
        W(vVar, attributes);
        C(vVar, attributes);
        L(vVar, attributes);
        this.f14670b.i(vVar);
    }

    private void P(g.b0 b0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                b0Var.f14461o = o0(strTrim);
            } else if (i12 == 2) {
                b0Var.f14462p = o0(strTrim);
            } else if (i12 == 3) {
                g.p pVarO0 = o0(strTrim);
                b0Var.f14463q = pVarO0;
                if (pVarO0.j()) {
                    throw new SVGParseException("Invalid <rect> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                g.p pVarO02 = o0(strTrim);
                b0Var.f14464r = pVarO02;
                if (pVarO02.j()) {
                    throw new SVGParseException("Invalid <rect> element. height cannot be negative");
                }
            } else if (i12 == 10) {
                g.p pVarO03 = o0(strTrim);
                b0Var.f14465s = pVarO03;
                if (pVarO03.j()) {
                    throw new SVGParseException("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i12 != 11) {
                continue;
            } else {
                g.p pVarO04 = o0(strTrim);
                b0Var.f14466t = pVarO04;
                if (pVarO04.j()) {
                    throw new SVGParseException("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void P0(Attributes attributes) throws SVGParseException {
        l("<pattern>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.y yVar = new g.y();
        yVar.f14556a = this.f14669a;
        yVar.f14557b = this.f14670b;
        D(yVar, attributes);
        S(yVar, attributes);
        C(yVar, attributes);
        Y(yVar, attributes);
        M(yVar, attributes);
        this.f14670b.i(yVar);
        this.f14670b = yVar;
    }

    private void Q(g.f0 f0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                f0Var.f14518q = o0(strTrim);
            } else if (i12 == 2) {
                f0Var.f14519r = o0(strTrim);
            } else if (i12 == 3) {
                g.p pVarO0 = o0(strTrim);
                f0Var.f14520s = pVarO0;
                if (pVarO0.j()) {
                    throw new SVGParseException("Invalid <svg> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                g.p pVarO02 = o0(strTrim);
                f0Var.f14521t = pVarO02;
                if (pVarO02.j()) {
                    throw new SVGParseException("Invalid <svg> element. height cannot be negative");
                }
            } else if (i12 == 5) {
                f0Var.f14522u = strTrim;
            }
        }
    }

    private void Q0(Attributes attributes) throws SVGParseException {
        l("<polygon>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.z a0Var = new g.a0();
        a0Var.f14556a = this.f14669a;
        a0Var.f14557b = this.f14670b;
        D(a0Var, attributes);
        S(a0Var, attributes);
        W(a0Var, attributes);
        C(a0Var, attributes);
        N(a0Var, attributes, "polygon");
        this.f14670b.i(a0Var);
    }

    private void R(g.d0 d0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()] == 37) {
                d0Var.f14476h = n0(strTrim);
            }
        }
    }

    private void R0(Attributes attributes) throws SVGParseException {
        l("<polyline>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.z zVar = new g.z();
        zVar.f14556a = this.f14669a;
        zVar.f14557b = this.f14670b;
        D(zVar, attributes);
        S(zVar, attributes);
        W(zVar, attributes);
        C(zVar, attributes);
        N(zVar, attributes, "polyline");
        this.f14670b.i(zVar);
    }

    private void S(g.l0 l0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (strTrim.length() != 0) {
                int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
                if (i12 == 45) {
                    E0(l0Var, strTrim);
                } else if (i12 != 46) {
                    if (l0Var.f14548e == null) {
                        l0Var.f14548e = new g.e0();
                    }
                    S0(l0Var.f14548e, attributes.getLocalName(i11), attributes.getValue(i11).trim());
                } else {
                    l0Var.f14550g = com.caverock.androidsvg.b.f(strTrim);
                }
            }
        }
    }

    static void S0(g.e0 e0Var, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (a.f14679b[g.a(str).ordinal()]) {
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 47 */:
                    g.o0 o0VarT0 = t0(str2);
                    e0Var.f14487b = o0VarT0;
                    if (o0VarT0 != null) {
                        e0Var.f14486a |= 1;
                    }
                    break;
                case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                    g.e0.a aVarE0 = e0(str2);
                    e0Var.f14488c = aVarE0;
                    if (aVarE0 != null) {
                        e0Var.f14486a |= 2;
                    }
                    break;
                case 49:
                    Float fR0 = r0(str2);
                    e0Var.f14489d = fR0;
                    if (fR0 != null) {
                        e0Var.f14486a |= 4;
                    }
                    break;
                case 50:
                    g.o0 o0VarT02 = t0(str2);
                    e0Var.f14491e = o0VarT02;
                    if (o0VarT02 != null) {
                        e0Var.f14486a |= 8;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 51 */:
                    Float fR02 = r0(str2);
                    e0Var.f14492f = fR02;
                    if (fR02 != null) {
                        e0Var.f14486a |= 16;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 52 */:
                    e0Var.f14493g = o0(str2);
                    e0Var.f14486a |= 32;
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 53 */:
                    g.e0.c cVarC0 = C0(str2);
                    e0Var.f14494h = cVarC0;
                    if (cVarC0 != null) {
                        e0Var.f14486a |= 64;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 54 */:
                    g.e0.d dVarD0 = D0(str2);
                    e0Var.f14495i = dVarD0;
                    if (dVarD0 != null) {
                        e0Var.f14486a |= 128;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 55 */:
                    e0Var.f14496j = Float.valueOf(f0(str2));
                    e0Var.f14486a |= 256;
                    break;
                case R.styleable.AppCompatTheme_colorError /* 56 */:
                    if (!"none".equals(str2)) {
                        g.p[] pVarArrB0 = B0(str2);
                        e0Var.f14497k = pVarArrB0;
                        if (pVarArrB0 != null) {
                            e0Var.f14486a |= 512;
                        }
                    } else {
                        e0Var.f14497k = null;
                        e0Var.f14486a |= 512;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 57 */:
                    e0Var.f14498l = o0(str2);
                    e0Var.f14486a |= ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 58 */:
                    e0Var.f14499m = r0(str2);
                    e0Var.f14486a |= ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLSX;
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    e0Var.f14500n = b0(str2);
                    e0Var.f14486a |= ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_PDF;
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    h0(e0Var, str2);
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    List<String> listI0 = i0(str2);
                    e0Var.f14501o = listI0;
                    if (listI0 != null) {
                        e0Var.f14486a |= 8192;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                    g.p pVarJ0 = j0(str2);
                    e0Var.f14502p = pVarJ0;
                    if (pVarJ0 != null) {
                        e0Var.f14486a |= 16384;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 63 */:
                    Integer numL0 = l0(str2);
                    e0Var.f14503q = numL0;
                    if (numL0 != null) {
                        e0Var.f14486a |= 32768;
                    }
                    break;
                case 64:
                    g.e0.b bVarK0 = k0(str2);
                    e0Var.f14504r = bVarK0;
                    if (bVarK0 != null) {
                        e0Var.f14486a |= 65536;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 65 */:
                    g.e0.EnumC0235g enumC0235gH0 = H0(str2);
                    e0Var.f14506x = enumC0235gH0;
                    if (enumC0235gH0 != null) {
                        e0Var.f14486a |= 131072;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                    g.e0.h hVarI0 = I0(str2);
                    e0Var.f14508y = hVarI0;
                    if (hVarI0 != null) {
                        e0Var.f14486a |= 68719476736L;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 67 */:
                    g.e0.f fVarG0 = G0(str2);
                    e0Var.A = fVarG0;
                    if (fVarG0 != null) {
                        e0Var.f14486a |= 262144;
                    }
                    break;
                case 68:
                    Boolean boolS0 = s0(str2);
                    e0Var.B = boolS0;
                    if (boolS0 != null) {
                        e0Var.f14486a |= 524288;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 69 */:
                    String strM0 = m0(str2, str);
                    e0Var.D = strM0;
                    e0Var.E = strM0;
                    e0Var.F = strM0;
                    e0Var.f14486a |= 14680064;
                    break;
                case 70:
                    e0Var.D = m0(str2, str);
                    e0Var.f14486a |= 2097152;
                    break;
                case R.styleable.AppCompatTheme_homeAsUpIndicator /* 71 */:
                    e0Var.E = m0(str2, str);
                    e0Var.f14486a |= 4194304;
                    break;
                case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                    e0Var.F = m0(str2, str);
                    e0Var.f14486a |= 8388608;
                    break;
                case R.styleable.AppCompatTheme_listChoiceBackgroundIndicator /* 73 */:
                    if (str2.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            e0Var.H = Boolean.valueOf(!str2.equals("none"));
                            e0Var.f14486a |= 16777216;
                            break;
                        }
                    }
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated /* 74 */:
                    if (str2.indexOf(R.styleable.AppCompatTheme_windowMinWidthMajor) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            e0Var.L = Boolean.valueOf(str2.equals("visible"));
                            e0Var.f14486a |= 33554432;
                            break;
                        }
                    }
                    break;
                case R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated /* 75 */:
                    if (str2.equals("currentColor")) {
                        e0Var.M = g.C0236g.a();
                    } else {
                        try {
                            e0Var.M = b0(str2);
                        } catch (SVGParseException e11) {
                            Log.w("SVGParser", e11.getMessage());
                            return;
                        }
                    }
                    e0Var.f14486a |= 67108864;
                    break;
                case 76:
                    e0Var.N = r0(str2);
                    e0Var.f14486a |= 134217728;
                    break;
                case R.styleable.AppCompatTheme_listMenuViewStyle /* 77 */:
                    g.c cVarA0 = a0(str2);
                    e0Var.C = cVarA0;
                    if (cVarA0 != null) {
                        e0Var.f14486a |= 1048576;
                    }
                    break;
                case R.styleable.AppCompatTheme_listPopupWindowStyle /* 78 */:
                    e0Var.Q = m0(str2, str);
                    e0Var.f14486a |= 268435456;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeight /* 79 */:
                    e0Var.X = e0(str2);
                    e0Var.f14486a |= 536870912;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightLarge /* 80 */:
                    e0Var.Y = m0(str2, str);
                    e0Var.f14486a |= 1073741824;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemHeightSmall /* 81 */:
                    if (str2.equals("currentColor")) {
                        e0Var.Z = g.C0236g.a();
                    } else {
                        try {
                            e0Var.Z = b0(str2);
                        } catch (SVGParseException e12) {
                            Log.w("SVGParser", e12.getMessage());
                            return;
                        }
                    }
                    e0Var.f14486a |= 2147483648L;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                    e0Var.f14490d1 = r0(str2);
                    e0Var.f14486a |= 4294967296L;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingLeft /* 83 */:
                    if (str2.equals("currentColor")) {
                        e0Var.f14505s1 = g.C0236g.a();
                    } else {
                        try {
                            e0Var.f14505s1 = b0(str2);
                        } catch (SVGParseException e13) {
                            Log.w("SVGParser", e13.getMessage());
                            return;
                        }
                    }
                    e0Var.f14486a |= 8589934592L;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingRight /* 84 */:
                    e0Var.f14507x1 = r0(str2);
                    e0Var.f14486a |= 17179869184L;
                    break;
                case R.styleable.AppCompatTheme_listPreferredItemPaddingStart /* 85 */:
                    g.e0.i iVarM0 = M0(str2);
                    e0Var.f14509y1 = iVarM0;
                    if (iVarM0 != null) {
                        e0Var.f14486a |= 34359738368L;
                    }
                    break;
                case R.styleable.AppCompatTheme_panelBackground /* 86 */:
                    g.e0.e eVarY0 = y0(str2);
                    e0Var.W1 = eVarY0;
                    if (eVarY0 != null) {
                        e0Var.f14486a |= 137438953472L;
                    }
                    break;
            }
        } catch (SVGParseException unused) {
        }
    }

    private void T(g.u0 u0Var, Attributes attributes) {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()] == 6 && ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11)))) {
                u0Var.f14591o = strTrim;
            }
        }
    }

    private void T0(Attributes attributes) throws SVGParseException {
        l("<radialGradient>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.q0 q0Var = new g.q0();
        q0Var.f14556a = this.f14669a;
        q0Var.f14557b = this.f14670b;
        D(q0Var, attributes);
        S(q0Var, attributes);
        F(q0Var, attributes);
        O(q0Var, attributes);
        this.f14670b.i(q0Var);
        this.f14670b = q0Var;
    }

    private void U(g.z0 z0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 != 6) {
                if (i12 == 39) {
                    z0Var.f14611p = o0(strTrim);
                }
            } else if ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                z0Var.f14610o = strTrim;
            }
        }
    }

    private void U0(Attributes attributes) throws SVGParseException {
        l("<rect>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.b0 b0Var = new g.b0();
        b0Var.f14556a = this.f14669a;
        b0Var.f14557b = this.f14670b;
        D(b0Var, attributes);
        S(b0Var, attributes);
        W(b0Var, attributes);
        C(b0Var, attributes);
        P(b0Var, attributes);
        this.f14670b.i(b0Var);
    }

    private void V(g.a1 a1Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                a1Var.f14453o = p0(strTrim);
            } else if (i12 == 2) {
                a1Var.f14454p = p0(strTrim);
            } else if (i12 == 19) {
                a1Var.f14455q = p0(strTrim);
            } else if (i12 == 20) {
                a1Var.f14456r = p0(strTrim);
            }
        }
    }

    private void V0(Attributes attributes) throws SVGParseException {
        l("<solidColor>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.c0 c0Var = new g.c0();
        c0Var.f14556a = this.f14669a;
        c0Var.f14557b = this.f14670b;
        D(c0Var, attributes);
        S(c0Var, attributes);
        this.f14670b.i(c0Var);
        this.f14670b = c0Var;
    }

    private void W(g.n nVar, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            if (g.a(attributes.getLocalName(i11)) == g.transform) {
                nVar.l(J0(attributes.getValue(i11)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0() {
        this.f14669a = new com.caverock.androidsvg.g();
    }

    private void X(g.e1 e1Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                e1Var.f14511q = o0(strTrim);
            } else if (i12 == 2) {
                e1Var.f14512r = o0(strTrim);
            } else if (i12 == 3) {
                g.p pVarO0 = o0(strTrim);
                e1Var.f14513s = pVarO0;
                if (pVarO0.j()) {
                    throw new SVGParseException("Invalid <use> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                g.p pVarO02 = o0(strTrim);
                e1Var.f14514t = pVarO02;
                if (pVarO02.j()) {
                    throw new SVGParseException("Invalid <use> element. height cannot be negative");
                }
            } else if (i12 == 6 && ("".equals(attributes.getURI(i11)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11)))) {
                e1Var.f14510p = strTrim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        if (this.f14671c) {
            this.f14672d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            h hVarA = h.a(str2);
            switch (a.f14678a[hVarA.ordinal()]) {
                case 1:
                    a1(attributes);
                    break;
                case 2:
                case 3:
                    q(attributes);
                    break;
                case 4:
                    m(attributes);
                    break;
                case 5:
                    i1(attributes);
                    break;
                case 6:
                    O0(attributes);
                    break;
                case 7:
                    U0(attributes);
                    break;
                case 8:
                    i(attributes);
                    break;
                case 9:
                    n(attributes);
                    break;
                case 10:
                    v(attributes);
                    break;
                case 11:
                    R0(attributes);
                    break;
                case 12:
                    Q0(attributes);
                    break;
                case 13:
                    d1(attributes);
                    break;
                case 14:
                    h1(attributes);
                    break;
                case 15:
                    g1(attributes);
                    break;
                case 16:
                    k1(attributes);
                    break;
                case 17:
                    b1(attributes);
                    break;
                case 18:
                    x(attributes);
                    break;
                case 19:
                    w(attributes);
                    break;
                case 20:
                    T0(attributes);
                    break;
                case 21:
                    Y0(attributes);
                    break;
                case 22:
                case 23:
                    this.f14673e = true;
                    this.f14674f = hVarA;
                    break;
                case 24:
                    k(attributes);
                    break;
                case 25:
                    f1(attributes);
                    break;
                case 26:
                    P0(attributes);
                    break;
                case 27:
                    u(attributes);
                    break;
                case 28:
                    j1(attributes);
                    break;
                case 29:
                    y(attributes);
                    break;
                case 30:
                    Z0(attributes);
                    break;
                case 31:
                    V0(attributes);
                    break;
                default:
                    this.f14671c = true;
                    this.f14672d = 1;
                    break;
            }
        }
    }

    private void Y(g.r0 r0Var, Attributes attributes) throws SVGParseException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 7) {
                w0(r0Var, strTrim);
            } else if (i12 == 87) {
                r0Var.f14582p = N0(strTrim);
            }
        }
    }

    private void Y0(Attributes attributes) throws SVGParseException {
        l("<stop>", new Object[0]);
        g.j0 j0Var = this.f14670b;
        if (j0Var == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof g.j)) {
            throw new SVGParseException("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        g.d0 d0Var = new g.d0();
        d0Var.f14556a = this.f14669a;
        d0Var.f14557b = this.f14670b;
        D(d0Var, attributes);
        S(d0Var, attributes);
        R(d0Var, attributes);
        this.f14670b.i(d0Var);
        this.f14670b = d0Var;
    }

    private void Z(String str) {
        this.f14669a.a(new com.caverock.androidsvg.b(b.f.screen, b.u.Document).d(str));
    }

    private void Z0(Attributes attributes) throws SVGParseException {
        l("<style>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        String str = OTCCPAGeolocationConstants.ALL;
        boolean zEquals = true;
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f14679b[g.a(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i12 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && com.caverock.androidsvg.b.b(str, b.f.screen)) {
            this.f14676h = true;
        } else {
            this.f14671c = true;
            this.f14672d = 1;
        }
    }

    private static g.c a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        C0238i c0238i = new C0238i(str.substring(5));
        c0238i.A();
        g.p pVarQ0 = q0(c0238i);
        c0238i.z();
        g.p pVarQ02 = q0(c0238i);
        c0238i.z();
        g.p pVarQ03 = q0(c0238i);
        c0238i.z();
        g.p pVarQ04 = q0(c0238i);
        c0238i.A();
        if (c0238i.f(')') || c0238i.h()) {
            return new g.c(pVarQ0, pVarQ02, pVarQ03, pVarQ04);
        }
        return null;
    }

    private void a1(Attributes attributes) throws SVGParseException {
        l("<svg>", new Object[0]);
        g.f0 f0Var = new g.f0();
        f0Var.f14556a = this.f14669a;
        f0Var.f14557b = this.f14670b;
        D(f0Var, attributes);
        S(f0Var, attributes);
        C(f0Var, attributes);
        Y(f0Var, attributes);
        Q(f0Var, attributes);
        g.j0 j0Var = this.f14670b;
        if (j0Var == null) {
            this.f14669a.u(f0Var);
        } else {
            j0Var.i(f0Var);
        }
        this.f14670b = f0Var;
    }

    private static g.f b0(String str) throws SVGParseException {
        if (str.charAt(0) == '#') {
            com.caverock.androidsvg.c cVarB = com.caverock.androidsvg.c.b(str, 1, str.length());
            if (cVarB == null) {
                throw new SVGParseException("Bad hex colour value: " + str);
            }
            int iA = cVarB.a();
            if (iA == 4) {
                int iD = cVarB.d();
                int i11 = iD & 3840;
                int i12 = iD & 240;
                int i13 = iD & 15;
                return new g.f(i13 | (i11 << 8) | (-16777216) | (i11 << 12) | (i12 << 8) | (i12 << 4) | (i13 << 4));
            }
            if (iA == 5) {
                int iD2 = cVarB.d();
                int i14 = 61440 & iD2;
                int i15 = iD2 & 3840;
                int i16 = iD2 & 240;
                int i17 = iD2 & 15;
                return new g.f((i17 << 24) | (i17 << 28) | (i14 << 8) | (i14 << 4) | (i15 << 4) | i15 | i16 | (i16 >> 4));
            }
            if (iA == 7) {
                return new g.f(cVarB.d() | (-16777216));
            }
            if (iA == 9) {
                return new g.f((cVarB.d() >>> 8) | (cVarB.d() << 24));
            }
            throw new SVGParseException("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return c0(lowerCase);
            }
            C0238i c0238i = new C0238i(str.substring(zStartsWith2 ? 5 : 4));
            c0238i.A();
            float fN = c0238i.n();
            float fD = c0238i.d(fN);
            if (!Float.isNaN(fD)) {
                c0238i.f('%');
            }
            float fD2 = c0238i.d(fD);
            if (!Float.isNaN(fD2)) {
                c0238i.f('%');
            }
            if (!zStartsWith2) {
                c0238i.A();
                if (!Float.isNaN(fD2) && c0238i.f(')')) {
                    return new g.f(s(fN, fD, fD2) | (-16777216));
                }
                throw new SVGParseException("Bad hsl() colour value: " + str);
            }
            float fD3 = c0238i.d(fD2);
            c0238i.A();
            if (!Float.isNaN(fD3) && c0238i.f(')')) {
                return new g.f((j(fD3 * 256.0f) << 24) | s(fN, fD, fD2));
            }
            throw new SVGParseException("Bad hsla() colour value: " + str);
        }
        C0238i c0238i2 = new C0238i(str.substring(zStartsWith ? 5 : 4));
        c0238i2.A();
        float fN2 = c0238i2.n();
        if (!Float.isNaN(fN2) && c0238i2.f('%')) {
            fN2 = (fN2 * 256.0f) / 100.0f;
        }
        float fD4 = c0238i2.d(fN2);
        if (!Float.isNaN(fD4) && c0238i2.f('%')) {
            fD4 = (fD4 * 256.0f) / 100.0f;
        }
        float fD5 = c0238i2.d(fD4);
        if (!Float.isNaN(fD5) && c0238i2.f('%')) {
            fD5 = (fD5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            c0238i2.A();
            if (!Float.isNaN(fD5) && c0238i2.f(')')) {
                return new g.f((j(fN2) << 16) | (-16777216) | (j(fD4) << 8) | j(fD5));
            }
            throw new SVGParseException("Bad rgb() colour value: " + str);
        }
        float fD6 = c0238i2.d(fD5);
        c0238i2.A();
        if (!Float.isNaN(fD6) && c0238i2.f(')')) {
            return new g.f((j(fD6 * 256.0f) << 24) | (j(fN2) << 16) | (j(fD4) << 8) | j(fD5));
        }
        throw new SVGParseException("Bad rgba() colour value: " + str);
    }

    private void b1(Attributes attributes) throws SVGParseException {
        l("<symbol>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.r0 t0Var = new g.t0();
        t0Var.f14556a = this.f14669a;
        t0Var.f14557b = this.f14670b;
        D(t0Var, attributes);
        S(t0Var, attributes);
        C(t0Var, attributes);
        Y(t0Var, attributes);
        this.f14670b.i(t0Var);
        this.f14670b = t0Var;
    }

    private static g.f c0(String str) throws SVGParseException {
        Integer numA = c.a(str);
        if (numA != null) {
            return new g.f(numA.intValue());
        }
        throw new SVGParseException("Invalid colour keyword: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1(String str) throws SVGParseException {
        if (this.f14671c) {
            return;
        }
        if (this.f14673e) {
            if (this.f14675g == null) {
                this.f14675g = new StringBuilder(str.length());
            }
            this.f14675g.append(str);
        } else if (this.f14676h) {
            if (this.f14677i == null) {
                this.f14677i = new StringBuilder(str.length());
            }
            this.f14677i.append(str);
        } else if (this.f14670b instanceof g.y0) {
            h(str);
        }
    }

    private static g.o0 d0(String str) {
        str.getClass();
        if (str.equals("none")) {
            return g.f.f14516c;
        }
        if (str.equals("currentColor")) {
            return g.C0236g.a();
        }
        try {
            return b0(str);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    private void d1(Attributes attributes) throws SVGParseException {
        l("<text>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.w0 w0Var = new g.w0();
        w0Var.f14556a = this.f14669a;
        w0Var.f14557b = this.f14670b;
        D(w0Var, attributes);
        S(w0Var, attributes);
        W(w0Var, attributes);
        C(w0Var, attributes);
        V(w0Var, attributes);
        this.f14670b.i(w0Var);
        this.f14670b = w0Var;
    }

    private static g.e0.a e0(String str) {
        if ("nonzero".equals(str)) {
            return g.e0.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return g.e0.a.EvenOdd;
        }
        return null;
    }

    private void e1(char[] cArr, int i11, int i12) throws SVGParseException {
        if (this.f14671c) {
            return;
        }
        if (this.f14673e) {
            if (this.f14675g == null) {
                this.f14675g = new StringBuilder(i12);
            }
            this.f14675g.append(cArr, i11, i12);
        } else if (this.f14676h) {
            if (this.f14677i == null) {
                this.f14677i = new StringBuilder(i12);
            }
            this.f14677i.append(cArr, i11, i12);
        } else if (this.f14670b instanceof g.y0) {
            h(new String(cArr, i11, i12));
        }
    }

    private static float f0(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return g0(str, 0, length);
        }
        throw new SVGParseException("Invalid float value (empty string)");
    }

    private void f1(Attributes attributes) throws SVGParseException {
        l("<textPath>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.z0 z0Var = new g.z0();
        z0Var.f14556a = this.f14669a;
        z0Var.f14557b = this.f14670b;
        D(z0Var, attributes);
        S(z0Var, attributes);
        C(z0Var, attributes);
        U(z0Var, attributes);
        this.f14670b.i(z0Var);
        this.f14670b = z0Var;
        g.j0 j0Var = z0Var.f14557b;
        if (j0Var instanceof g.b1) {
            z0Var.p((g.b1) j0Var);
        } else {
            z0Var.p(((g.x0) j0Var).d());
        }
    }

    private static float g0(String str, int i11, int i12) throws SVGParseException {
        float fB = new com.caverock.androidsvg.d().b(str, i11, i12);
        if (!Float.isNaN(fB)) {
            return fB;
        }
        throw new SVGParseException("Invalid float value: " + str);
    }

    private void g1(Attributes attributes) throws SVGParseException {
        l("<tref>", new Object[0]);
        g.j0 j0Var = this.f14670b;
        if (j0Var == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof g.y0)) {
            throw new SVGParseException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        g.u0 u0Var = new g.u0();
        u0Var.f14556a = this.f14669a;
        u0Var.f14557b = this.f14670b;
        D(u0Var, attributes);
        S(u0Var, attributes);
        C(u0Var, attributes);
        T(u0Var, attributes);
        this.f14670b.i(u0Var);
        g.j0 j0Var2 = u0Var.f14557b;
        if (j0Var2 instanceof g.b1) {
            u0Var.p((g.b1) j0Var2);
        } else {
            u0Var.p(((g.x0) j0Var2).d());
        }
    }

    private void h(String str) throws SVGParseException {
        g.h0 h0Var = (g.h0) this.f14670b;
        int size = h0Var.f14524i.size();
        g.n0 n0Var = size == 0 ? null : h0Var.f14524i.get(size - 1);
        if (!(n0Var instanceof g.c1)) {
            this.f14670b.i(new g.c1(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        g.c1 c1Var = (g.c1) n0Var;
        sb2.append(c1Var.f14471c);
        sb2.append(str);
        c1Var.f14471c = sb2.toString();
    }

    private static void h0(g.e0 e0Var, String str) {
        String strS;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            C0238i c0238i = new C0238i(str);
            Integer numA = null;
            g.e0.b bVarK0 = null;
            String str2 = null;
            while (true) {
                strS = c0238i.s('/');
                c0238i.A();
                if (strS != null) {
                    if (numA != null && bVarK0 != null) {
                        break;
                    }
                    if (!strS.equals(Constants.NORMAL) && (numA != null || (numA = e.a(strS)) == null)) {
                        if (bVarK0 != null || (bVarK0 = k0(strS)) == null) {
                            if (str2 != null || !strS.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strS;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            g.p pVarJ0 = j0(strS);
            if (c0238i.f('/')) {
                c0238i.A();
                String strR = c0238i.r();
                if (strR != null) {
                    try {
                        o0(strR);
                    } catch (SVGParseException unused) {
                        return;
                    }
                }
                c0238i.A();
            }
            e0Var.f14501o = i0(c0238i.y());
            e0Var.f14502p = pVarJ0;
            e0Var.f14503q = Integer.valueOf(numA == null ? Constants.MINIMAL_ERROR_STATUS_CODE : numA.intValue());
            if (bVarK0 == null) {
                bVarK0 = g.e0.b.Normal;
            }
            e0Var.f14504r = bVarK0;
            e0Var.f14486a |= 122880;
        }
    }

    private void h1(Attributes attributes) throws SVGParseException {
        l("<tspan>", new Object[0]);
        g.j0 j0Var = this.f14670b;
        if (j0Var == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof g.y0)) {
            throw new SVGParseException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        g.v0 v0Var = new g.v0();
        v0Var.f14556a = this.f14669a;
        v0Var.f14557b = this.f14670b;
        D(v0Var, attributes);
        S(v0Var, attributes);
        C(v0Var, attributes);
        V(v0Var, attributes);
        this.f14670b.i(v0Var);
        this.f14670b = v0Var;
        g.j0 j0Var2 = v0Var.f14557b;
        if (j0Var2 instanceof g.b1) {
            v0Var.p((g.b1) j0Var2);
        } else {
            v0Var.p(((g.x0) j0Var2).d());
        }
    }

    private void i(Attributes attributes) throws SVGParseException {
        l("<circle>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.d dVar = new g.d();
        dVar.f14556a = this.f14669a;
        dVar.f14557b = this.f14670b;
        D(dVar, attributes);
        S(dVar, attributes);
        W(dVar, attributes);
        C(dVar, attributes);
        A(dVar, attributes);
        this.f14670b.i(dVar);
    }

    private static List<String> i0(String str) {
        C0238i c0238i = new C0238i(str);
        ArrayList arrayList = null;
        do {
            String strQ = c0238i.q();
            if (strQ == null) {
                strQ = c0238i.u(',');
            }
            if (strQ == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strQ);
            c0238i.z();
        } while (!c0238i.h());
        return arrayList;
    }

    private void i1(Attributes attributes) throws SVGParseException {
        l("<use>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.e1 e1Var = new g.e1();
        e1Var.f14556a = this.f14669a;
        e1Var.f14557b = this.f14670b;
        D(e1Var, attributes);
        S(e1Var, attributes);
        W(e1Var, attributes);
        C(e1Var, attributes);
        X(e1Var, attributes);
        this.f14670b.i(e1Var);
        this.f14670b = e1Var;
    }

    private static int j(float f11) {
        if (f11 < 0.0f) {
            return 0;
        }
        if (f11 > 255.0f) {
            return 255;
        }
        return Math.round(f11);
    }

    private static g.p j0(String str) {
        try {
            g.p pVarA = d.a(str);
            return pVarA == null ? o0(str) : pVarA;
        } catch (SVGParseException unused) {
            return null;
        }
    }

    private void j1(Attributes attributes) throws SVGParseException {
        l("<view>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.r0 f1Var = new g.f1();
        f1Var.f14556a = this.f14669a;
        f1Var.f14557b = this.f14670b;
        D(f1Var, attributes);
        C(f1Var, attributes);
        Y(f1Var, attributes);
        this.f14670b.i(f1Var);
        this.f14670b = f1Var;
    }

    private void k(Attributes attributes) throws SVGParseException {
        l("<clipPath>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.e eVar = new g.e();
        eVar.f14556a = this.f14669a;
        eVar.f14557b = this.f14670b;
        D(eVar, attributes);
        S(eVar, attributes);
        W(eVar, attributes);
        C(eVar, attributes);
        B(eVar, attributes);
        this.f14670b.i(eVar);
        this.f14670b = eVar;
    }

    private static g.e0.b k0(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return g.e0.b.Oblique;
            case "italic":
                return g.e0.b.Italic;
            case "normal":
                return g.e0.b.Normal;
            default:
                return null;
        }
    }

    private void k1(Attributes attributes) throws SVGParseException {
        l("<switch>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.s0 s0Var = new g.s0();
        s0Var.f14556a = this.f14669a;
        s0Var.f14557b = this.f14670b;
        D(s0Var, attributes);
        S(s0Var, attributes);
        W(s0Var, attributes);
        C(s0Var, attributes);
        this.f14670b.i(s0Var);
        this.f14670b = s0Var;
    }

    private static Integer l0(String str) {
        return e.a(str);
    }

    private void m(Attributes attributes) throws SVGParseException {
        l("<defs>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.h hVar = new g.h();
        hVar.f14556a = this.f14669a;
        hVar.f14557b = this.f14670b;
        D(hVar, attributes);
        S(hVar, attributes);
        W(hVar, attributes);
        this.f14670b.i(hVar);
        this.f14670b = hVar;
    }

    private static String m0(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    private void n(Attributes attributes) throws SVGParseException {
        l("<ellipse>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.i iVar = new g.i();
        iVar.f14556a = this.f14669a;
        iVar.f14557b = this.f14670b;
        D(iVar, attributes);
        S(iVar, attributes);
        W(iVar, attributes);
        C(iVar, attributes);
        E(iVar, attributes);
        this.f14670b.i(iVar);
    }

    private Float n0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z11 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z11 = false;
        }
        try {
            float fG0 = g0(str, 0, length);
            float f11 = 100.0f;
            if (z11) {
                fG0 /= 100.0f;
            }
            if (fG0 < 0.0f) {
                f11 = 0.0f;
            } else if (fG0 <= 100.0f) {
                f11 = fG0;
            }
            return Float.valueOf(f11);
        } catch (NumberFormatException e11) {
            throw new SVGParseException("Invalid offset value in <stop>: " + str, e11);
        }
    }

    static g.p o0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length value (empty string)");
        }
        int length = str.length();
        g.d1 d1VarValueOf = g.d1.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            d1VarValueOf = g.d1.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                d1VarValueOf = g.d1.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new g.p(g0(str, 0, length), d1VarValueOf);
        } catch (NumberFormatException e11) {
            throw new SVGParseException("Invalid length value: " + str, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2, String str3) throws SVGParseException {
        if (this.f14671c) {
            int i11 = this.f14672d - 1;
            this.f14672d = i11;
            if (i11 == 0) {
                this.f14671c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i12 = a.f14678a[h.a(str2).ordinal()];
            if (i12 != 1 && i12 != 2 && i12 != 4 && i12 != 5 && i12 != 13 && i12 != 14) {
                switch (i12) {
                    case 22:
                    case 23:
                        this.f14673e = false;
                        StringBuilder sb2 = this.f14675g;
                        if (sb2 != null) {
                            h hVar = this.f14674f;
                            if (hVar == h.title) {
                                this.f14669a.v(sb2.toString());
                            } else if (hVar == h.desc) {
                                this.f14669a.q(sb2.toString());
                            }
                            this.f14675g.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb3 = this.f14677i;
                        if (sb3 != null) {
                            this.f14676h = false;
                            Z(sb3.toString());
                            this.f14677i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f14670b = ((g.n0) this.f14670b).f14557b;
        }
    }

    private static List<g.p> p0(String str) throws SVGParseException {
        if (str.length() == 0) {
            throw new SVGParseException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        C0238i c0238i = new C0238i(str);
        c0238i.A();
        while (!c0238i.h()) {
            float fN = c0238i.n();
            if (Float.isNaN(fN)) {
                throw new SVGParseException("Invalid length list value: " + c0238i.b());
            }
            g.d1 d1VarV = c0238i.v();
            if (d1VarV == null) {
                d1VarV = g.d1.px;
            }
            arrayList.add(new g.p(fN, d1VarV));
            c0238i.z();
        }
        return arrayList;
    }

    private void q(Attributes attributes) throws SVGParseException {
        l("<g>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.m mVar = new g.m();
        mVar.f14556a = this.f14669a;
        mVar.f14557b = this.f14670b;
        D(mVar, attributes);
        S(mVar, attributes);
        W(mVar, attributes);
        C(mVar, attributes);
        this.f14670b.i(mVar);
        this.f14670b = mVar;
    }

    private static g.p q0(C0238i c0238i) {
        return c0238i.g("auto") ? new g.p(0.0f) : c0238i.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, Map<String, String> map) {
        if (str.equals("xml-stylesheet")) {
            com.caverock.androidsvg.g.k();
        }
    }

    private static Float r0(String str) {
        try {
            float fF0 = f0(str);
            float f11 = 0.0f;
            if (fF0 < 0.0f) {
                fF0 = f11;
            } else {
                f11 = 1.0f;
                if (fF0 > 1.0f) {
                    fF0 = f11;
                }
            }
            return Float.valueOf(fF0);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    private static int s(float f11, float f12, float f13) {
        float f14 = f11 % 360.0f;
        if (f11 < 0.0f) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f12 / 100.0f;
        float f17 = f13 / 100.0f;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        float f18 = f17 >= 0.0f ? f17 > 1.0f ? 1.0f : f17 : 0.0f;
        float f19 = f18 <= 0.5f ? (f16 + 1.0f) * f18 : (f18 + f16) - (f16 * f18);
        float f21 = (f18 * 2.0f) - f19;
        return j(t(f21, f19, f15 - 2.0f) * 256.0f) | (j(t(f21, f19, f15 + 2.0f) * 256.0f) << 16) | (j(t(f21, f19, f15) * 256.0f) << 8);
    }

    private static Boolean s0(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    private static float t(float f11, float f12, float f13) {
        float f14;
        if (f13 < 0.0f) {
            f13 += 6.0f;
        }
        if (f13 >= 6.0f) {
            f13 -= 6.0f;
        }
        if (f13 < 1.0f) {
            f14 = (f12 - f11) * f13;
        } else {
            if (f13 < 3.0f) {
                return f12;
            }
            if (f13 >= 4.0f) {
                return f11;
            }
            f14 = (f12 - f11) * (4.0f - f13);
        }
        return f14 + f11;
    }

    private static g.o0 t0(String str) {
        if (!str.startsWith("url(")) {
            return d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new g.u(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new g.u(strTrim, strTrim2.length() > 0 ? d0(strTrim2) : null);
    }

    private void u(Attributes attributes) throws SVGParseException {
        l("<image>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.o oVar = new g.o();
        oVar.f14556a = this.f14669a;
        oVar.f14557b = this.f14670b;
        D(oVar, attributes);
        S(oVar, attributes);
        W(oVar, attributes);
        C(oVar, attributes);
        G(oVar, attributes);
        this.f14670b.i(oVar);
        this.f14670b = oVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0293, code lost:
    
        android.util.Log.e("SVGParser", "Bad path coords for " + ((char) r11) + " path segment");
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0280 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.caverock.androidsvg.g.w u0(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.i.u0(java.lang.String):com.caverock.androidsvg.g$w");
    }

    private void v(Attributes attributes) throws SVGParseException {
        l("<line>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.q qVar = new g.q();
        qVar.f14556a = this.f14669a;
        qVar.f14557b = this.f14670b;
        D(qVar, attributes);
        S(qVar, attributes);
        W(qVar, attributes);
        C(qVar, attributes);
        H(qVar, attributes);
        this.f14670b.i(qVar);
    }

    static com.caverock.androidsvg.e v0(String str) throws SVGParseException {
        e.b bVar;
        C0238i c0238i = new C0238i(str);
        c0238i.A();
        String strR = c0238i.r();
        if ("defer".equals(strR)) {
            c0238i.A();
            strR = c0238i.r();
        }
        e.a aVarA = b.a(strR);
        c0238i.A();
        if (c0238i.h()) {
            bVar = null;
        } else {
            String strR2 = c0238i.r();
            strR2.getClass();
            if (strR2.equals("meet")) {
                bVar = e.b.meet;
            } else {
                if (!strR2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: " + str);
                }
                bVar = e.b.slice;
            }
        }
        return new com.caverock.androidsvg.e(aVarA, bVar);
    }

    private void w(Attributes attributes) throws SVGParseException {
        l("<linearGradient>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.m0 m0Var = new g.m0();
        m0Var.f14556a = this.f14669a;
        m0Var.f14557b = this.f14670b;
        D(m0Var, attributes);
        S(m0Var, attributes);
        F(m0Var, attributes);
        I(m0Var, attributes);
        this.f14670b.i(m0Var);
        this.f14670b = m0Var;
    }

    private static void w0(g.p0 p0Var, String str) throws SVGParseException {
        p0Var.f14566o = v0(str);
    }

    private void x(Attributes attributes) throws SVGParseException {
        l("<marker>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.r rVar = new g.r();
        rVar.f14556a = this.f14669a;
        rVar.f14557b = this.f14670b;
        D(rVar, attributes);
        S(rVar, attributes);
        C(rVar, attributes);
        Y(rVar, attributes);
        J(rVar, attributes);
        this.f14670b.i(rVar);
        this.f14670b = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> x0(C0238i c0238i) {
        HashMap map = new HashMap();
        c0238i.A();
        String strS = c0238i.s('=');
        while (strS != null) {
            c0238i.f('=');
            map.put(strS, c0238i.q());
            c0238i.A();
            strS = c0238i.s('=');
        }
        return map;
    }

    private void y(Attributes attributes) throws SVGParseException {
        l("<mask>", new Object[0]);
        if (this.f14670b == null) {
            throw new SVGParseException("Invalid document. Root element must be <svg>");
        }
        g.s sVar = new g.s();
        sVar.f14556a = this.f14669a;
        sVar.f14557b = this.f14670b;
        D(sVar, attributes);
        S(sVar, attributes);
        C(sVar, attributes);
        K(sVar, attributes);
        this.f14670b.i(sVar);
        this.f14670b = sVar;
    }

    private static g.e0.e y0(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return g.e0.e.optimizeQuality;
            case "auto":
                return g.e0.e.auto;
            case "optimizeSpeed":
                return g.e0.e.optimizeSpeed;
            default:
                return null;
        }
    }

    private static Set<String> z0(String str) {
        C0238i c0238i = new C0238i(str);
        HashSet hashSet = new HashSet();
        while (!c0238i.h()) {
            String strR = c0238i.r();
            if (strR.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strR.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            c0238i.A();
        }
        return hashSet;
    }

    com.caverock.androidsvg.g z(InputStream inputStream, boolean z11) throws SVGParseException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i11 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i11 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            L0(inputStream, z11);
            return this.f14669a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
    }

    private void l(String str, Object... objArr) {
    }
}
