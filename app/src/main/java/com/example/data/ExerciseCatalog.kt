package com.example.data

import com.example.model.BodyFocus
import com.example.model.DifficultyLevel
import com.example.model.EquipmentType
import com.example.model.Exercise
import com.example.model.FitnessGoal

object ExerciseCatalog {

    val allExercises: List<Exercise> = listOf(
        Exercise(
            id = "sq_classic",
            name = "Sentadillas clásicas",
            shortSummary = "Fortalece piernas y glúteos con un patrón funcional diario.",
            focus = BodyFocus.LEGS_GLUTES,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 40,
            repsHint = "12–16 repeticiones",
            caloriesPerMinute = 7.2,
            musclesWorked = listOf("Cuádriceps", "Glúteos", "Isquiotibiales", "Core"),
            steps = listOf(
                "Coloca los pies al ancho de los hombros con las puntas ligeramente hacia afuera.",
                "Lleva la cadera hacia atrás y abajo como si fueras a sentarte en una silla invisible.",
                "Mantén el pecho erguido y las rodillas alineadas con las puntas de los pies.",
                "Empuja con los talones para volver arriba apretando glúteos al finalizar."
            ),
            formTip = "Evita que las rodillas se junten hacia adentro al subir; reparte el peso en toda la planta.",
            easierAlternative = "Haz media sentadilla o toca suavemente una silla detrás de ti antes de subir.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "lunge_alt",
            name = "Zancadas alternas",
            shortSummary = "Trabaja equilibrio, fuerza unilateral y estabilidad de cadera.",
            focus = BodyFocus.LEGS_GLUTES,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 40,
            repsHint = "10 por pierna",
            caloriesPerMinute = 7.8,
            musclesWorked = listOf("Cuádriceps", "Glúteos", "Estabilizadores de cadera"),
            steps = listOf(
                "Desde pie firme, da un paso largo hacia atrás con una pierna.",
                "Flexiona ambas rodillas formando ángulos cercanos a 90° sin golpear el suelo.",
                "Mantén el torso vertical y el abdomen ligeramente activo.",
                "Impúlsate con la pierna delantera para volver al inicio y alterna de lado."
            ),
            formTip = "Hacer la zancada hacia atrás protege mejor las rodillas que dar el paso hacia adelante.",
            easierAlternative = "Apoya una mano en una pared o respaldo de silla y reduce la profundidad.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "glute_bridge",
            name = "Puente de glúteos",
            shortSummary = "Activa la cadena posterior y protege la zona lumbar.",
            focus = BodyFocus.LEGS_GLUTES,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 40,
            repsHint = "15 repeticiones controladas",
            caloriesPerMinute = 5.4,
            musclesWorked = listOf("Glúteos", "Isquiotibiales", "Espalda baja"),
            steps = listOf(
                "Recuéstate boca arriba con las rodillas flexionadas y pies apoyados cerca de los glúteos.",
                "Apoya los brazos relajados a los costados con las palmas hacia abajo.",
                "Eleva la cadera empujando con los talones hasta formar una línea recta de hombros a rodillas.",
                "Sostén 1 segundo arriba apretando glúteos y baja vértebra por vértebra."
            ),
            formTip = "No arquees en exceso la espalda baja; detén la subida cuando tu torso quede alineado.",
            easierAlternative = "Haz pausas breves apoyando completamente la cadera entre cada repetición.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH, FitnessGoal.MOBILITY_POSTURE)
        ),
        Exercise(
            id = "wall_sit",
            name = "Silla isométrica en pared",
            shortSummary = "Resistencia pura de cuádriceps sin impacto en articulaciones.",
            focus = BodyFocus.LEGS_GLUTES,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 35,
            repsHint = "Sostener 30–45 s",
            caloriesPerMinute = 6.2,
            musclesWorked = listOf("Cuádriceps", "Glúteos", "Core"),
            steps = listOf(
                "Apoya completamente la espalda contra una pared lisa y camina dos pasos al frente.",
                "Deslízate hacia abajo hasta que tus muslos queden paralelos al suelo.",
                "Alinea los tobillos justo debajo de las rodillas y mantén las manos fuera de las piernas.",
                "Respira de forma constante mientras sostienes la postura."
            ),
            formTip = "Evita presionar las manos sobre tus muslos; cruza los brazos o apóyalos en la pared.",
            easierAlternative = "Sube ligeramente la cadera (ángulo más abierto) para reducir la carga.",
            goals = setOf(FitnessGoal.TONE_STRENGTH, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "calf_raises",
            name = "Elevación de talones",
            shortSummary = "Fortalece gemelos y tobillos para caminar y correr mejor.",
            focus = BodyFocus.LEGS_GLUTES,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 35,
            repsHint = "18–22 repeticiones",
            caloriesPerMinute = 4.6,
            musclesWorked = listOf("Gemelos", "Sóleo", "Tobillos"),
            steps = listOf(
                "Ponte de pie con los pies separados al ancho de la cadera.",
                "Eleva ambos talones lo más alto posible cargando el peso sobre los metatarsos.",
                "Pausa un instante arriba manteniendo los tobillos firmes.",
                "Desciende lentamente controlando la bajada sin dejarte caer."
            ),
            formTip = "Sube en 1 segundo y baja en 2 segundos para maximizar el estímulo muscular.",
            easierAlternative = "Apoya suavemente las yemas de los dedos en una pared o silla para mayor equilibrio.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.MOBILITY_POSTURE)
        ),
        Exercise(
            id = "pushups",
            name = "Flexiones de pecho",
            shortSummary = "El ejercicio clásico para pecho, hombros, tríceps y core.",
            focus = BodyFocus.UPPER_BODY,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "8–14 repeticiones",
            caloriesPerMinute = 7.5,
            musclesWorked = listOf("Pectorales", "Tríceps", "Hombros", "Abdomen"),
            steps = listOf(
                "Apoya las manos un poco más anchas que tus hombros y extiende las piernas atrás.",
                "Activa abdomen y glúteos para mantener el cuerpo como una tabla firme.",
                "Flexiona los codos en un ángulo de 45° respecto al torso bajando el pecho hacia el suelo.",
                "Empuja el piso con fuerza hasta extender los brazos sin bloquear bruscamente los codos."
            ),
            formTip = "Mantén el cuello neutro mirando unos centímetros delante de tus manos.",
            easierAlternative = "Apoya las rodillas en la colchoneta o haz las flexiones inclinadas contra una mesa o pared.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "chair_dips",
            name = "Fondos de tríceps en silla",
            shortSummary = "Define la parte posterior de los brazos usando una silla firme.",
            focus = BodyFocus.UPPER_BODY,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.CHAIR,
            defaultDurationSec = 35,
            repsHint = "10–15 repeticiones",
            caloriesPerMinute = 6.3,
            musclesWorked = listOf("Tríceps", "Deltoides anterior", "Pectoral"),
            steps = listOf(
                "Apoya una silla estable contra la pared y coloca tus manos en el borde del asiento.",
                "Adelanta los pies manteniendo las rodillas flexionadas y la espalda cerca de la silla.",
                "Flexiona los codos hacia atrás bajando el torso de forma controlada.",
                "Extiende los brazos para volver arriba sin encoger los hombros hacia las orejas."
            ),
            formTip = "Mantén la espalda muy cerca del borde de la silla para proteger los hombros.",
            easierAlternative = "Acerca más los pies a la silla y reduce el rango de bajada.",
            goals = setOf(FitnessGoal.TONE_STRENGTH, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "superman_hold",
            name = "Superman lumbar",
            shortSummary = "Fortalece espalda alta y baja para contrarrestar horas sentado.",
            focus = BodyFocus.UPPER_BODY,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "12 elevaciones lentas",
            caloriesPerMinute = 4.8,
            musclesWorked = listOf("Espalda baja", "Dorsales", "Glúteos", "Hombros"),
            steps = listOf(
                "Acuéstate boca abajo con los brazos extendidos hacia adelante y piernas estiradas.",
                "Mira hacia el suelo para mantener la columna cervical alineada.",
                "Eleva suavemente pecho, brazos y piernas unos centímetros del suelo al mismo tiempo.",
                "Sostén 2 segundos arriba y desciende de forma relajada."
            ),
            formTip = "Prioriza estirarte a lo largo más que subir demasiado alto.",
            easierAlternative = "Eleva solo brazo derecho con pierna izquierda de forma alternada.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH, FitnessGoal.MOBILITY_POSTURE)
        ),
        Exercise(
            id = "shoulder_taps",
            name = "Toques de hombro en plancha",
            shortSummary = "Estabilidad anti-rotación para hombros y zona media.",
            focus = BodyFocus.UPPER_BODY,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 40,
            repsHint = "16–20 toques alternos",
            caloriesPerMinute = 7.0,
            musclesWorked = listOf("Hombros", "Core profundo", "Tríceps", "Oblicuos"),
            steps = listOf(
                "Adopta una posición de plancha alta con muñecas debajo de los hombros.",
                "Separa ligeramente los pies para crear una base más estable.",
                "Lleva la mano derecha al hombro izquierdo sin balancear la cadera.",
                "Vuelve a apoyar con suavidad y repite con el otro brazo."
            ),
            formTip = "Imagina que llevas un vaso de agua sobre la espalda baja y no puedes derramarlo.",
            easierAlternative = "Realízalo apoyando las rodillas en la colchoneta manteniendo la cadera firme.",
            goals = setOf(FitnessGoal.TONE_STRENGTH, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "pike_pushup",
            name = "Flexión pica para hombros",
            shortSummary = "Enfoca la fuerza en hombros y parte alta del torso sin pesas.",
            focus = BodyFocus.UPPER_BODY,
            difficulty = DifficultyLevel.ADVANCED,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "8–12 repeticiones",
            caloriesPerMinute = 7.8,
            musclesWorked = listOf("Hombros", "Tríceps", "Pectoral superior"),
            steps = listOf(
                "Desde plancha alta, camina con los pies hacia adelante formando una V invertida.",
                "Mantén la cadera elevada y las manos firmes al ancho de los hombros.",
                "Flexiona los codos bajando la coronilla hacia un punto delante de tus manos.",
                "Empuja con potencia para regresar a la posición inicial."
            ),
            formTip = "Dobla ligeramente las rodillas si sientes tensión excesiva en la parte posterior de las piernas.",
            easierAlternative = "Realiza flexiones inclinadas o sostén la posición de V invertida 25 segundos.",
            goals = setOf(FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "plank_forearm",
            name = "Plancha de antebrazos",
            shortSummary = "Estabiliza toda tu faja abdominal y mejora tu postura diaria.",
            focus = BodyFocus.CORE,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "Sostener 30–50 s",
            caloriesPerMinute = 5.5,
            musclesWorked = listOf("Transverso abdominal", "Recto abdominal", "Hombros", "Glúteos"),
            steps = listOf(
                "Apoya los antebrazos paralelos con los codos exactamente bajo los hombros.",
                "Extiende las piernas atrás apoyando las puntas de los pies.",
                "Aprieta glúteos y lleva el ombligo suavemente hacia la columna.",
                "Mantén una línea recta de cabeza a talones respirando de forma fluida."
            ),
            formTip = "Si la espalda baja comienza a hundirse, descansa 5 segundos y retoma con buena técnica.",
            easierAlternative = "Apoya las rodillas en la colchoneta manteniendo el torso largo y firme.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH, FitnessGoal.MOBILITY_POSTURE)
        ),
        Exercise(
            id = "bicycle_crunch",
            name = "Bicicleta abdominal",
            shortSummary = "Activa oblicuos y abdomen completo con movimiento controlado.",
            focus = BodyFocus.CORE,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 40,
            repsHint = "16–24 cruces lentos",
            caloriesPerMinute = 6.9,
            musclesWorked = listOf("Oblicuos", "Recto abdominal", "Flexores de cadera"),
            steps = listOf(
                "Acuéstate boca arriba con las manos suavemente detrás de la cabeza y piernas elevadas.",
                "Lleva el hombro derecho hacia la rodilla izquierda mientras extiendes la pierna derecha.",
                "Mantén la espalda baja pegada a la colchoneta durante todo el giro.",
                "Cambia de lado con ritmo constante y sin tirar del cuello."
            ),
            formTip = "Piensa en acercar el hombro y no solo el codo; hacerlo lento trabaja el doble.",
            easierAlternative = "Mantén los pies apoyados y alterna subir una rodilla a la vez hacia el pecho.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH, FitnessGoal.CARDIO_BURN)
        ),
        Exercise(
            id = "dead_bug",
            name = "Dead Bug controlado",
            shortSummary = "Control profundo del core ideal para cuidar la espalda baja.",
            focus = BodyFocus.CORE,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 40,
            repsHint = "10–12 repeticiones por lado",
            caloriesPerMinute = 5.0,
            musclesWorked = listOf("Core profundo", "Oblicuos", "Estabilidad lumbar"),
            steps = listOf(
                "Recuéstate boca arriba con brazos apuntando al techo y rodillas flexionadas a 90°.",
                "Presiona suavemente la zona lumbar contra el suelo activando el abdomen.",
                "Extiende simultáneamente el brazo derecho atrás y la pierna izquierda hacia el frente.",
                "Exhala al volver al centro y repite con el lado contrario."
            ),
            formTip = "Si notas que la espalda se despega del suelo, extiende la pierna un poco más arriba.",
            easierAlternative = "Mueve únicamente las piernas dejando ambos brazos quietos apuntando al techo.",
            goals = setOf(FitnessGoal.STAY_FIT, FitnessGoal.MOBILITY_POSTURE, FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "side_plank",
            name = "Plancha lateral",
            shortSummary = "Fortalece cintura, oblicuos y glúteo medio de forma simétrica.",
            focus = BodyFocus.CORE,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 40,
            repsHint = "20 s por cada lado",
            caloriesPerMinute = 5.8,
            musclesWorked = listOf("Oblicuos", "Glúteo medio", "Hombros"),
            steps = listOf(
                "Colócate de lado apoyando el antebrazo con el codo alineado debajo del hombro.",
                "Apila un pie sobre otro o coloca el pie superior ligeramente adelante.",
                "Eleva la cadera formando una diagonal limpia y cambia de lado a mitad de tiempo."
            ),
            formTip = "Empuja activamente el suelo con el antebrazo para no colapsar el hombro.",
            easierAlternative = "Flexiona la rodilla inferior y apóyala en la colchoneta para acortar la palanca.",
            goals = setOf(FitnessGoal.TONE_STRENGTH, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "leg_raises",
            name = "Elevación de piernas",
            shortSummary = "Enfoca la porción inferior del abdomen con control excéntrico.",
            focus = BodyFocus.CORE,
            difficulty = DifficultyLevel.ADVANCED,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "10–14 repeticiones",
            caloriesPerMinute = 6.4,
            musclesWorked = listOf("Abdomen inferior", "Core", "Flexores de cadera"),
            steps = listOf(
                "Acuéstate boca arriba con las piernas extendidas y las manos a los costados o bajo glúteos.",
                "Eleva ambas piernas juntas hasta formar un ángulo de 90° con el torso.",
                "Desciende lentamente manteniendo la espalda baja pegada al piso y frena antes de tocar el suelo."
            ),
            formTip = "Bajar despacio es la parte más valiosa del ejercicio; evita rebotar.",
            easierAlternative = "Flexiona las rodillas a 90° y toca suavemente el suelo con un talón a la vez.",
            goals = setOf(FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "jumping_jacks",
            name = "Saltos de tijera (Jumping Jacks)",
            shortSummary = "Eleva el pulso en segundos activando todo el cuerpo.",
            focus = BodyFocus.CARDIO,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 40,
            repsHint = "Ritmo fluido continuo",
            caloriesPerMinute = 9.5,
            musclesWorked = listOf("Cuerpo completo", "Gemelos", "Hombros", "Cardiovascular"),
            steps = listOf(
                "Comienza de pie con los pies juntos y los brazos relajados a los lados.",
                "Salta suavemente separando los pies mientras llevas los brazos por encima de la cabeza.",
                "Vuelve al centro con otro salto ligero cayendo sobre la punta de los pies.",
                "Mantén una respiración rítmica durante todo el intervalo."
            ),
            formTip = "Aterriza con rodillas ligeramente flexionadas para amortiguar y evitar ruido en casa.",
            easierAlternative = "Haz pasos laterales sin salto levantando ambos brazos al mismo ritmo.",
            goals = setOf(FitnessGoal.CARDIO_BURN, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "high_knees",
            name = "Rodillas arriba (Skipping)",
            shortSummary = "Cardio intenso en el sitio que activa piernas y abdomen.",
            focus = BodyFocus.CARDIO,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 35,
            repsHint = "Paso rápido y ligero",
            caloriesPerMinute = 10.4,
            musclesWorked = listOf("Cardiovascular", "Flexores de cadera", "Abdomen", "Gemelos"),
            steps = listOf(
                "Ponte de pie con el torso erguido y los codos flexionados a 90°.",
                "Corre en el lugar elevando alternadamente las rodillas hacia la altura de la cadera.",
                "Acompaña el movimiento braceando con energía y mantén el abdomen firme."
            ),
            formTip = "Evita inclinarte hacia atrás; mantén el pecho ligeramente proyectado al frente.",
            easierAlternative = "Marcha en el sitio sin impacto subiendo las rodillas con energía y braceo rápido.",
            goals = setOf(FitnessGoal.CARDIO_BURN, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "mountain_climbers",
            name = "Escaladores (Mountain Climbers)",
            shortSummary = "Combina cardio exigente con fuerza de abdomen y hombros.",
            focus = BodyFocus.CARDIO,
            difficulty = DifficultyLevel.INTERMEDIATE,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "Ritmo ágil controlado",
            caloriesPerMinute = 9.8,
            musclesWorked = listOf("Core", "Hombros", "Cuádriceps", "Cardiovascular"),
            steps = listOf(
                "Colócate en plancha alta con las manos directamente debajo de los hombros.",
                "Lleva la rodilla derecha hacia el pecho manteniendo la cadera baja y estable.",
                "Cambia rápidamente de pierna alternando en un movimiento fluido de carrera."
            ),
            formTip = "No levantes demasiado los glúteos; mantén los hombros alineados sobre tus muñecas.",
            easierAlternative = "Apoya las manos sobre una silla estable o haz el movimiento a paso lento.",
            goals = setOf(FitnessGoal.CARDIO_BURN, FitnessGoal.STAY_FIT, FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "burpees_clean",
            name = "Burpees sin impacto o completos",
            shortSummary = "Máximo acondicionamiento de cuerpo completo en poco espacio.",
            focus = BodyFocus.FULL_BODY,
            difficulty = DifficultyLevel.ADVANCED,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 35,
            repsHint = "8–12 ciclos continuos",
            caloriesPerMinute = 11.2,
            musclesWorked = listOf("Cuerpo completo", "Piernas", "Pecho", "Core", "Cardiovascular"),
            steps = listOf(
                "Desde pie, baja a cuclillas apoyando las manos firmemente en el suelo.",
                "Lleva los pies atrás con un paso o salto controlado hasta quedar en plancha alta.",
                "Recoge los pies hacia las manos y ponte de pie con un salto ligero o elevando los brazos."
            ),
            formTip = "Controla la plancha sin dejar caer la cadera antes de recoger las piernas.",
            easierAlternative = "Camina hacia atrás y hacia adelante en lugar de saltar, y termina elevando talones.",
            goals = setOf(FitnessGoal.CARDIO_BURN, FitnessGoal.TONE_STRENGTH)
        ),
        Exercise(
            id = "lateral_shuffles",
            name = "Desplazamientos laterales",
            shortSummary = "Agilidad cardiovascular silenciosa ideal para pisos o departamentos.",
            focus = BodyFocus.CARDIO,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.NONE,
            defaultDurationSec = 40,
            repsHint = "2 pasos a cada lado",
            caloriesPerMinute = 8.4,
            musclesWorked = listOf("Glúteo medio", "Cuádriceps", "Cardiovascular"),
            steps = listOf(
                "Flexiona ligeramente rodillas y cadera en postura atlética baja.",
                "Da dos pasos rápidos hacia la derecha tocando suavemente hacia la rodilla externa.",
                "Repite inmediatamente hacia la izquierda sin cruzar los pies."
            ),
            formTip = "Mantén la mirada al frente y la espalda larga al bajar la mano.",
            easierAlternative = "Realiza un solo paso lateral amplio sin bajar tanto la cadera.",
            goals = setOf(FitnessGoal.CARDIO_BURN, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "cat_cow",
            name = "Gato-Vaca (Movilidad espinal)",
            shortSummary = "Despierta tu columna y alivia rigidez de cuello y espalda.",
            focus = BodyFocus.MOBILITY,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 45,
            repsHint = "8–10 ciclos con respiración",
            caloriesPerMinute = 3.2,
            musclesWorked = listOf("Columna dorsal", "Zona lumbar", "Cuello", "Hombros"),
            steps = listOf(
                "Colócate en cuatro apoyos con muñecas bajo hombros y rodillas bajo caderas.",
                "Inhala abriendo el pecho hacia adelante y bajando suavemente el abdomen.",
                "Exhala redondeando toda la espalda hacia el techo y soltando la cabeza."
            ),
            formTip = "Deja que tu respiración marque el ritmo; nunca fuerces el cuello hacia arriba.",
            easierAlternative = "Puedes hacerlo sentado en una silla apoyando las manos en tus rodillas.",
            goals = setOf(FitnessGoal.MOBILITY_POSTURE, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "child_pose_reach",
            name = "Postura del niño con apertura",
            shortSummary = "Estira espalda, hombros y caderas mientras bajas revoluciones.",
            focus = BodyFocus.MOBILITY,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 45,
            repsHint = "Respiración profunda",
            caloriesPerMinute = 2.6,
            musclesWorked = listOf("Dorsales", "Hombros", "Espalda baja", "Caderas"),
            steps = listOf(
                "Arrodíllate en la colchoneta separando ligeramente las rodillas y juntando los pies atrás.",
                "Lleva los glúteos hacia los talones y extiende los brazos largos hacia adelante.",
                "Apoya la frente y respira profundamente expandiendo las costillas."
            ),
            formTip = "Camina unos centímetros con las manos hacia la izquierda y luego a la derecha para estirar costados.",
            easierAlternative = "Coloca un cojín entre glúteos y talones si sientes molestia en las rodillas.",
            goals = setOf(FitnessGoal.MOBILITY_POSTURE, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "hip_flexor_stretch",
            name = "Apertura de flexores de cadera",
            shortSummary = "Compensa horas de escritorio liberando caderas y psoas.",
            focus = BodyFocus.MOBILITY,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 45,
            repsHint = "22 s por cada pierna",
            caloriesPerMinute = 3.1,
            musclesWorked = listOf("Flexores de cadera", "Cuádriceps", "Core"),
            steps = listOf(
                "Apoya una rodilla sobre la colchoneta y coloca el otro pie adelante a 90°.",
                "Aprieta suavemente el glúteo de la pierna trasera y desplaza la cadera ligeramente al frente.",
                "Eleva el brazo del mismo lado para profundizar el estiramiento y cambia a mitad de tiempo."
            ),
            formTip = "Mantén el torso erguido sin arquear la espalda baja.",
            easierAlternative = "Dobla la colchoneta bajo la rodilla de apoyo para mayor comodidad.",
            goals = setOf(FitnessGoal.MOBILITY_POSTURE, FitnessGoal.STAY_FIT)
        ),
        Exercise(
            id = "thoracic_open",
            name = "Rotación torácica en el suelo",
            shortSummary = "Abre pecho y hombros mejorando respiración y postura.",
            focus = BodyFocus.MOBILITY,
            difficulty = DifficultyLevel.BEGINNER,
            equipment = EquipmentType.MAT,
            defaultDurationSec = 45,
            repsHint = "5 rotaciones por lado",
            caloriesPerMinute = 2.9,
            musclesWorked = listOf("Espalda media", "Pectoral", "Hombros"),
            steps = listOf(
                "Recuéstate de lado con rodillas flexionadas a 90° juntas y brazos extendidos al frente.",
                "Abre el brazo superior dibujando un arco hacia el lado contrario siguiendo la mano con la mirada.",
                "Inhala abierto 2 segundos, cierra despacio y cambia de lado a la mitad."
            ),
            formTip = "Mantén las rodillas juntas en contacto con el suelo para que el giro ocurra en la espalda alta.",
            easierAlternative = "Coloca un cojín entre las rodillas para mantener la cadera alineada sin esfuerzo.",
            goals = setOf(FitnessGoal.MOBILITY_POSTURE, FitnessGoal.STAY_FIT)
        )
    )

    fun findById(id: String): Exercise? = allExercises.firstOrNull { it.id == id }
}
