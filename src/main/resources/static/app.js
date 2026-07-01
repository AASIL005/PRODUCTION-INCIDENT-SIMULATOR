async function loadHealth() {
    try {
        const response = await fetch("/health");
        const data = await response.json();

        const healthElement =
            document.getElementById("healthStatus");

        healthElement.textContent = data.status;

   if (data.status === "HEALTHY") {

       healthElement.textContent = "HEALTHY";
       healthElement.className =
           "status-badge status-healthy";

   } else {

       healthElement.textContent = "DEGRADED";
       healthElement.className =
           "status-badge status-degraded";
   }

    } catch (error) {
        document.getElementById("healthStatus")
            .textContent = "Unavailable";
    }
}

async function loadMetrics() {
    try {
        const response = await fetch("/metrics");
        const data = await response.json();

        document.getElementById("totalRequests")
            .textContent = data.totalRequests;

        document.getElementById("slowRequests")
            .textContent = data.slowRequests;

       document.getElementById("avgResponseTime")
           .textContent =
           data.averageResponseTimeMs + " ms";

       document.getElementById("maxResponseTime")
               .textContent =
               data.maxResponseTimeMs + " ms";

    } catch (error) {
        console.error(error);
    }
}

async function loadTimeline() {

    try {

        const response =
            await fetch("/timeline");

        const data =
            await response.json();

        const timeline =
            document.getElementById(
                "timelineList"
            );

        timeline.innerHTML = "";

        data.forEach(item => {

            const li =
                document.createElement("li");

            const date =
                new Date(item.timestamp);

            li.innerHTML =
                `<strong>${item.event}</strong><br>
                 <small>${date.toLocaleString()}</small>`;

            timeline.appendChild(li);
        });

    } catch (error) {
        console.error(error);
    }
}
async function loadFaultStatus() {

    try {

        const response =
            await fetch("/faults/status");

        const data =
            await response.json();

        const status =
            document.getElementById(
                "faultStatus"
            );

        const latency =
            document.getElementById(
                "faultLatency"
            );

        const remaining =
            document.getElementById(
                "faultRemaining"
            );

        if (data.latencyEnabled) {

            status.textContent =
                "LATENCY ENABLED";

            latency.textContent =
                "Latency: "
                + data.latencyMs
                + " ms";

            remaining.textContent =
                "Remaining: "
                + data.remainingSeconds
                + " sec";

        } else {

            status.textContent =
                "No Active Faults";

            latency.textContent = "";

            remaining.textContent = "";
        }

    } catch (e) {

        console.error(e);
    }
}

async function loadDashboard() {

    await loadHealth();
    await loadMetrics();
    await loadTimeline();
    await loadFaultStatus();
}

loadDashboard();

setInterval(loadDashboard, 5000);