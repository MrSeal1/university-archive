const express = require('express');
const swaggerUi = require('swagger-ui-express');
const swaggerJsDoc = require('swagger-jsdoc');

const app = express();
const port = 8080;

app.listen(port, () => {
    console.log('Server is running, listening on: ' + port);
});

const swaggerOptions = {
    definition : {
        openapi: '3.0.0',
        info: {
            title: 'Hello world program tester',
            description: 'valami',
            // ... todo
        }
    }
}

const swaggerDocs = swaggerJsDoc(swaggerOptions);
app.use('/api', swaggerUi.serve, swaggerUi.setup(swaggerDocs));

/**
 * @swagger
 * /:
 * get:
 *      summary: Welcome message
 *      description: Welcome to swagger
 *      responses:
 *          200:
 *              description: Returns a mysterious string
 */
app.get('/', (req, res) => {
    res.send(`Hello world`);
});

