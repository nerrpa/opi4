const SVG_SIZE = 300;
const CANVAS_R_VALUE = 100;
const DEFAULT_R_VALUE = 1;

// Центр
const C = SVG_SIZE / 2;

// Перевод "величины R" в SVG-пиксели.
// Мы хотим, чтобы визуальный размер области МЕНЯЛСЯ при смене R.
// Тогда "пиксели на 1 единицу" = CANVAS_R_VALUE / R.
function pxPerUnitR() {
    const r = getRValue();
    if (!r || isNaN(r) || r <= 0) return CANVAS_R_VALUE; // fallback
    return CANVAS_R_VALUE / r;
}

// ---- координатные преобразования для точек ----
function fromTableToSvgX(x){
    return x * pxPerUnitR() + C;
}

function fromTableToSvgY(y){
    return C - y * pxPerUnitR();
}

function fromSvgToRX(x){
    return (x - C) / pxPerUnitR();
}

function fromSvgToRY(y){
    return (C - y) / pxPerUnitR();
}

// ---- перерисовка области (фигур) при смене R ----
function redrawArea(){
    const scale = pxPerUnitR();

    // координаты для R и R/2 в пикселях
    const xR   = C + 1 * scale;
    const yR   = C - 1 * scale;
    const xR2  = C + 0.5 * scale;
    const yR2  = C - 0.5 * scale;

    // 1) Прямоугольник в 1 четверти: x in [0, R], y in [0, R]
    // В SVG: левый-нижний угол = (C, C), правый-верхний = (xR, yR)
    const rect = document.getElementById("area-rect");
    if (rect) {
        rect.setAttribute("points", `${xR},${yR} ${xR},${C} ${C},${C} ${C},${yR}`);
    }

    // 2) Треугольник в 3 четверти: x in [-R/2, 0], y in [-R/2, 0] и y >= -x - R/2
    // Точки: (0, -R/2), (0,0), (-R/2,0)
    const tri = document.getElementById("area-tri");
    if (tri) {
        const p1 = `${C},${C + 0.5 * scale}`;     // (0, -R/2)
        const p2 = `${C},${C}`;                   // (0, 0)
        const p3 = `${C - 0.5 * scale},${C}`;     // (-R/2, 0)
        tri.setAttribute("points", `${p2} ${p1} ${p3}`);
    }

    // 3) Сектор (четверть круга) в 4 четверти: x>=0, y<=0, x^2+y^2 <= (R/2)^2
    // Точка по X: (R/2,0), по Y: (0,-R/2)
    const sector = document.getElementById("area-sector");
    if (sector) {
        const x = C + 0.5 * scale;
        const y = C + 0.5 * scale;
        // дуга квадранта: от (R/2,0) до (0,-R/2)
        sector.setAttribute("d", `M ${x} ${C} C ${x} ${y}, ${C} ${y}, ${C} ${y} L ${C} ${C} Z`);
    }
}

// Рисует с таблицы точки
function drawDotsFromTable(){
    deleteAllPointsFromPlot();

    // лучше не менять весь html() svg, а добавлять element'ы — но оставим твой стиль, только безопаснее:
    setTimeout(() => {
        $("tbody tr").each(function (){
            const point = $(this);

            const x = parseFloat(point.find("td:first-child").text());
            const y = parseFloat(point.find("td:nth-child(2)").text());

            if (isNaN(x) || isNaN(y)) return;

            const color = checkResult(x, y, getRValue()) ? 'green' : 'red';

            const plot = $(".svg-wrapper svg");
            const contentToInsert = `<circle class="dot" 
                                         r="4" 
                                         cx="${fromTableToSvgX(x)}" 
                                         cy="${fromTableToSvgY(y)}" 
                                         fill="${color}"/>`;
            plot.append(contentToInsert);
        });
    }, 200);
}

// Удаляет точки с графика
function deleteAllPointsFromPlot(){
    $(".dot").remove();
}

// Внешняя функция для main.xhtml (кнопка очистки)
function clearPointsOnGraph(){
    deleteAllPointsFromPlot();
}

// Перерисовка при смене R (вызывай из AJAX/handler'а)
function redrawR(){
    redrawArea();
    drawDotsFromTable();
}

// Нажатие на график и отправка формы
function clickPlotHandler(e){
    const offset = $(this).offset();
    const x = e.pageX - offset.left;
    const y = e.pageY - offset.top;

    let xValue = fromSvgToRX(x);
    let yValue = fromSvgToRY(y);
    const rValue = getRValue();

    $(".pointX").val(xValue.toFixed(2));
    $(".pointY").val(yValue.toFixed(2));
    $(".pointR").val(rValue);
    $(".submitSvg").click();

    // после ajax лучше перерисовать в onevent, но пусть будет
    drawDotsFromTable();
}