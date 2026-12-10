const homeTeamInput = document.getElementById('inputHomeTeam');
const awayTeamInput = document.getElementById('inputAwayTeam');

const forfeitSwitch = document.getElementById('switchForfeit');
const teamAtFaultSelect = document.getElementById('teamAtFault');

const inningsContainerInner = document.getElementById('inningsContainerInner');

const addInningButton = document.getElementById('btnAddInning');

const totalHomeRunsElement = document.getElementById('totalHomeRuns');
const totalAwayRunsElement = document.getElementById('totalAwayRuns');

/* EVENT LISTENERS */

// List for page load in case it's an update call and the total scores need to be calculated.
document.addEventListener('DOMContentLoaded', updateInnings);

homeTeamInput.addEventListener('change', updateTeamAtFaultSelect);
awayTeamInput.addEventListener('change', updateTeamAtFaultSelect);

// Listen to forfeit checkbox to enable/disable other inputs.
forfeitSwitch.addEventListener('change', (event) => {
    if (event.target.checked) {
        // If checked, disable innings and enable team at fault select.
        setInningsState(true);
        setForfeitState(false);
    } else {
        // If unchecked, disable team at fault select and enable innings.
        setInningsState(false);
        setForfeitState(true);
    }
});

// Listen for a click to add a new inning row.
addInningButton.addEventListener('click', () => {
    const templateInning = document.getElementById('templateInningRow');

    // Get a deep copy of the template inning.
    const newInning = templateInning.content.cloneNode(true);

    // Append the inning element to the inner innings' container.
    inningsContainerInner.appendChild(newInning);

    // Recalculate numbering and set attributes.
    updateInnings();
});

/* FUNCTIONS */

function updateTotalScores() {
    let homeRuns = 0;
    let awayRuns = 0;

    Array.from(inningsContainerInner.querySelectorAll('input[type="number"]')).forEach(input => {
        const value = Number(input.value) || 0;
        if (input.dataset.field === "homeRuns") homeRuns += value;
        else awayRuns += value;
    });

    totalAwayRunsElement.textContent = awayRuns.toString();
    totalHomeRunsElement.textContent = homeRuns.toString();
}

function removeInning(element) {
    // Remove this row.
    element.parentElement.remove();

    // Fix inning numbering and total scores.
    updateInnings();
}

/**
 * Ensure the inning numbering is in a proper sequence and update the team score totals.
 */
function updateInnings() {
    // Get the inning rows.
    const innings = inningsContainerInner.querySelectorAll('.inning-row');

    innings.forEach((inning, index) => {
        // Set the inning number in the readonly text field. + 1 to account for zero-indexing.
        const inningNum = inning.querySelector('p[data-field="inningNumber"]');
        inningNum.textContent = (index + 1).toString();

        // Set the Spring MVC name and id attributes for each field that should map to an Inning object.
        const inputs = inning.querySelectorAll('input[data-field]');
        inputs.forEach(input => {
            const fieldName = input.dataset.field;
            input.name = `innings[${index}].${fieldName}`;
            input.id = `innings[${index}].${fieldName}`;

            // Add an event listener to the input to listen for changes to its value. When there's a change, update the total scores.
            input.addEventListener('change', updateTotalScores);
        });
    });

    // Update the elements with total scores.
    updateTotalScores();
}

function setInningsState(disabled) {
    const inningInputs = inningsContainerInner.querySelectorAll('.inning-row input[type="number"]');
    const buttons = inningsContainerInner.querySelectorAll('.remove-button');

    inningInputs.forEach(input => {
        input.disabled = disabled;
    });

    buttons.forEach(button => button.disabled = disabled);

    addInningButton.disabled = disabled;
}

function setForfeitState(disabled) {
    // If unchecked, disable and clear team at fault select and enable innings.
    teamAtFaultSelect.disabled = disabled;
    if (!disabled && teamAtFaultSelect.children.length === 0) updateTeamAtFaultSelect();
}

function updateTeamAtFaultSelect() {
    teamAtFaultSelect.innerHTML = "";

    const fragment = document.createDocumentFragment();

    // Add a blank option.
    fragment.appendChild(new Option("", ""));

    const teamNames = [homeTeamInput.value.trim(), awayTeamInput.value.trim()];

    if (teamNames[0] === teamNames[1]) teamNames.pop()

    teamNames.forEach(option => {
        fragment.appendChild(new Option(option, option));
    });

    teamAtFaultSelect.appendChild(fragment);
}