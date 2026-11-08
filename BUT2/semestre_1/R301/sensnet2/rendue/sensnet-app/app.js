var createError = require('http-errors');
var express = require('express');
var path = require('path');
var cookieParser = require('cookie-parser');
var logger = require('morgan');

var indexRouter = require('./routes/index');
var usersRouter = require('./routes/users');
var connect = require('./routes/connect');
var disconnect = require('./routes/disconnect');
var sensors = require('./routes/sensors');
var newSensors = require('./routes/new_sensors');
var uploadData = require('./routes/upload');
var formidable = require('formidable');
var session = require('express-session') ;

var app = express();

// view engine setup
app.set('views', path.join(__dirname, 'views'));
app.set('view engine', 'pug');

app.use(logger('dev'));
app.use(express.json());
app.use(express.urlencoded({ extended: false }));
app.use(cookieParser());
app.use(express.static(path.join(__dirname, 'public')));

app.use('/', indexRouter);
app.use('/users', usersRouter);
app.use('/connect',connect);
app.use('/disconnect',disconnect);
app.use('/sensors',sensors);
app.use('/newSensors', newSensors);
app.use('/upload',uploadData)


app.use(session({secret: 'mysecret',cookie: { secure: true }})) ;

// catch 404 and forward to error handler
app.use(function(req, res, next) {
  next(createError(404));
});

// error handler
app.use(function(err, req, res, next) {
  // set locals, only providing error in development
  res.locals.message = err.message;
  res.locals.error = req.app.get('env') === 'development' ? err : {};

  // render the error page
  res.status(err.status || 500);
  res.render('error');
});

module.exports = app;
